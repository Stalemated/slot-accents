package com.stalemated.slotaccents.pickup;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NewItemTrackerTest {
    private static final SlotUnits<String> EMPTY = new SlotUnits<>("air", 0);
    private static final OptionalInt NO_MENU = OptionalInt.empty();
    private static final OptionalInt INVENTORY = OptionalInt.of(0);
    private static final OptionalInt CHEST = OptionalInt.of(1);
    private static final OptionalInt CRAFTING_TABLE = OptionalInt.of(2);
    private static final int HAND = 0;
    private static final int CHESTPLATE = 1;

    private final NewItemTracker<String> tracker = new NewItemTracker<>();
    private final List<SlotUnits<String>> storage = new ArrayList<>(Collections.nCopies(36, EMPTY));
    private final List<SlotUnits<String>> equipment = new ArrayList<>(Collections.nCopies(5, EMPTY));
    private OptionalInt openMenu = NO_MENU;
    private int selectedSlot = HAND;

    @Test
    void theFirstContentsAreNotNew() {
        put(4, "diamond", 3);
        settle();

        assertNew();
    }

    @Test
    void aPickedUpItemIsNew() {
        settle();

        put(4, "diamond", 1);
        settle();

        assertNew(4);
    }

    @Test
    void aPickedUpStackThatFillsTwoSlotsIsNewInBoth() {
        put(4, "dirt", 60);
        settle();

        put(4, "dirt", 64);
        put(9, "dirt", 6);
        settle();

        assertNew(4, 9);
    }

    @Test
    void movingAndSplittingStacksIsNotNew() {
        put(4, "dirt", 64);
        put(5, "apple", 10);
        settle();

        put(4, "apple", 5);
        put(5, "dirt", 64);
        put(20, "apple", 5);
        settle();

        assertNew();
    }

    @Test
    void takingOffArmorIsNotNew() {
        wear(CHESTPLATE, "elytra");
        settle();

        openMenu = INVENTORY;
        equipment.set(CHESTPLATE, EMPTY);
        put(12, "elytra", 1);
        settle();

        assertNew();
    }

    @Test
    void theSlotThatGrewLeastIsNewWhenAStackMovedAtTheSameTime() {
        put(4, "dirt", 40);
        settle();

        clear(4);
        put(10, "dirt", 40);
        put(20, "dirt", 2);
        settle();

        assertNew(20);
    }

    @Test
    void aSortThatArrivesInPartsIsNotNew() {
        put(20, "dirt", 64);
        put(30, "apple", 10);
        settle();

        openMenu = INVENTORY;
        put(9, "apple", 10);
        tick();
        put(10, "dirt", 64);
        clear(20);
        tick();
        clear(30);
        settle();

        assertNew();
    }

    @Test
    void contentsThatNeverSettleAreComparedOnTheTenthTick() {
        settle();

        for (int dirt = 1; dirt < 10; dirt++) {
            put(9, "dirt", dirt);
            tick();
        }
        assertNew();

        put(9, "dirt", 10);
        tick();
        assertNew(9);
    }

    @Test
    void fillingABucketInHandIsNotNew() {
        put(HAND, "bucket", 1);
        settle();

        put(HAND, "water_bucket", 1);
        settle();

        assertNew();
    }

    @Test
    void fillingABucketAndSwitchingSlotsRightAwayIsNotNew() {
        put(HAND, "bucket", 1);
        settle();

        put(HAND, "water_bucket", 1);
        tick();
        selectedSlot = 3;
        settle();

        assertNew();
    }

    @Test
    void aBucketFilledFromAStackIsNewInItsOwnSlot() {
        put(HAND, "bucket", 16);
        settle();

        put(HAND, "bucket", 15);
        put(7, "water_bucket", 1);
        settle();

        assertNew(7);
    }

    @Test
    void anItemThatLandsInTheHandSlotWithAScreenOpenIsNew() {
        settle();

        openMenu = CHEST;
        put(HAND, "diamond", 1);
        settle();

        assertNew(HAND);
    }

    @Test
    void whatLeavesWithTheScreenOpenIsNotNewWhenItReturns() {
        put(4, "dirt", 64);
        settle();

        openMenu = CHEST;
        clear(4);
        settle();
        put(15, "dirt", 64);
        settle();

        assertNew();
    }

    @Test
    void onlyTheUnitsBeyondTheReturnedOnesAreNew() {
        put(4, "dirt", 10);
        settle();

        openMenu = CHEST;
        clear(4);
        settle();
        put(15, "dirt", 10);
        put(16, "dirt", 3);
        settle();

        assertNew(16);
    }

    @Test
    void whatTheTableReturnsAfterClosingIsNotNew() {
        put(4, "dirt", 8);
        settle();
        openMenu = CRAFTING_TABLE;
        clear(4);
        settle();

        openMenu = NO_MENU;
        tick(38);
        put(9, "dirt", 8);
        settle();

        assertNew();
    }

    @Test
    void whatLeavesRightBeforeClosingIsNotNewWhenItReturns() {
        put(4, "dirt", 8);
        settle();
        openMenu = CRAFTING_TABLE;
        settle();
        clear(4);
        tick();

        openMenu = NO_MENU;
        tracker.clearAll();
        settle();
        put(9, "dirt", 8);
        settle();

        assertNew();
    }

    @Test
    void whatWasLeftInAChestIsNewAfterFortyTicks() {
        put(4, "dirt", 8);
        settle();
        openMenu = CHEST;
        clear(4);
        settle();

        openMenu = NO_MENU;
        tick(41);
        put(9, "dirt", 8);
        settle();

        assertNew(9);
    }

    @Test
    void whatWasLeftInAChestIsNewWhenTakenFromTheNextScreen() {
        put(4, "dirt", 8);
        settle();
        openMenu = CHEST;
        clear(4);
        settle();

        openMenu = CRAFTING_TABLE;
        settle();
        put(9, "dirt", 8);
        settle();

        assertNew(9);
    }

    @Test
    void whatWasDroppedWithoutAScreenIsNewWhenPickedUp() {
        put(4, "dirt", 8);
        settle();

        clear(4);
        settle();
        put(9, "dirt", 8);
        settle();

        assertNew(9);
    }

    @Test
    void adoptedContentsAreNotNewButLaterPickupsAre() {
        settle();

        put(4, "diamond", 1);
        tracker.adopt(contents());
        settle();
        assertNew();

        put(5, "apple", 1);
        settle();
        assertNew(5);
    }

    @Test
    void aMarkIsForgottenWhenItsItemMoves() {
        settle();
        put(4, "diamond", 3);
        settle();

        clear(4);
        put(10, "diamond", 3);
        settle();

        assertNew();
    }

    @Test
    void aMarkIsForgottenWhenItsSlotLosesUnits() {
        settle();
        put(4, "diamond", 3);
        settle();

        put(4, "diamond", 2);
        settle();

        assertNew();
    }

    @Test
    void aMarkIsForgottenWhenAdoptedContentsReplaceItsItem() {
        settle();
        put(4, "diamond", 3);
        settle();

        put(4, "apple", 3);
        tracker.adopt(contents());

        assertNew();
    }

    @Test
    void aMarkStaysWhenAnotherStackJoinsIt() {
        put(9, "diamond", 2);
        settle();
        put(4, "diamond", 3);
        settle();

        clear(9);
        put(4, "diamond", 5);
        settle();

        assertNew(4);
    }

    @Test
    void clearingASlotKeepsTheOtherMarks() {
        settle();
        put(4, "diamond", 1);
        put(9, "dirt", 1);
        settle();

        tracker.clear(4);

        assertNew(9);
    }

    @Test
    void clearingEverythingAlsoCoversWhatWasStillArriving() {
        settle();
        openMenu = CHEST;
        put(4, "diamond", 1);
        settle();
        put(9, "dirt", 1);
        tick();

        openMenu = NO_MENU;
        tracker.clearAll();
        settle();
        assertNew();

        put(10, "apple", 1);
        settle();
        assertNew(10);
    }

    private void put(int slot, String item, int units) {
        storage.set(slot, new SlotUnits<>(item, units));
    }

    private void clear(int slot) {
        storage.set(slot, EMPTY);
    }

    private void wear(int slot, String item) {
        equipment.set(slot, new SlotUnits<>(item, 1));
    }

    private void settle() {
        tick(2);
    }

    private void tick(int times) {
        for (int i = 0; i < times; i++) tick();
    }

    private void tick() {
        tracker.tick(contents(), selectedSlot, openMenu);
    }

    private InventoryContents<String> contents() {
        return new InventoryContents<>(List.copyOf(storage), List.copyOf(equipment));
    }

    private void assertNew(Integer... slots) {
        assertEquals(Set.of(slots), tracker.newSlots());
    }
}
