package com.stalemated.slotaccents.pickup;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.IntStream;

public final class NewItemTracker<T> {
    private static final int LONGEST_WAIT_TICKS = 10;
    private static final int RETURN_MARGIN_TICKS = 40;

    private final Set<Integer> newSlots = new TreeSet<>();
    private final Map<T, Integer> lentUnits = new HashMap<>();

    private InventoryContents<T> baseline;
    private InventoryContents<T> latest;
    private int ticksChanged;
    private boolean changedOnScreen;
    private int handWhenChanged;
    private boolean changeAlreadySeen;

    private OptionalInt openMenu = OptionalInt.empty();
    private int ticksWithoutScreen;

    public Set<Integer> newSlots() {
        return Collections.unmodifiableSet(newSlots);
    }

    public void tick(InventoryContents<T> contents, int handSlot, OptionalInt menu) {
        followScreen(menu);
        if (baseline == null) {
            adopt(contents);
            return;
        }

        forgetSlotsThatLostTheirItem(contents);
        boolean settled = contents.equals(latest);
        latest = contents;
        if (contents.equals(baseline)) {
            ticksChanged = 0;
            return;
        }

        if (ticksChanged == 0) {
            changedOnScreen = menu.isPresent();
            handWhenChanged = handSlot;
            changeAlreadySeen = false;
        }
        ticksChanged++;
        if (!settled && ticksChanged < LONGEST_WAIT_TICKS) return;

        compareWithBaseline(contents);
        adopt(contents);
    }

    public void adopt(InventoryContents<T> contents) {
        forgetSlotsThatLostTheirItem(contents);
        baseline = contents;
        latest = contents;
        ticksChanged = 0;
    }

    public void clear(int slot) {
        newSlots.remove(slot);
    }

    public void clearAll() {
        newSlots.clear();
        changeAlreadySeen = true;
    }

    private void forgetSlotsThatLostTheirItem(InventoryContents<T> contents) {
        newSlots.removeIf(slot -> {
            SlotUnits<T> before = latest.storage().get(slot);
            return contents.unitsOf(before.item(), slot) < before.units();
        });
    }

    private void followScreen(OptionalInt menu) {
        boolean anotherScreen = menu.isPresent() && !menu.equals(openMenu);
        openMenu = menu;
        ticksWithoutScreen = menu.isPresent() ? 0 : ticksWithoutScreen + 1;
        if (anotherScreen || ticksWithoutScreen > RETURN_MARGIN_TICKS) lentUnits.clear();
    }

    private void compareWithBaseline(InventoryContents<T> contents) {
        Map<T, Integer> gainedUnits = contents.totals();
        baseline.totals().forEach((item, units) -> gainedUnits.merge(item, -units, Integer::sum));

        gainedUnits.forEach((item, gained) -> {
            if (gained < 0 && changedOnScreen) lentUnits.merge(item, -gained, Integer::sum);
            if (gained <= 0) return;

            int newUnits = gained - takeBack(item, gained);
            if (!changeAlreadySeen) markGrownSlots(contents, item, newUnits);
        });
    }

    private int takeBack(T item, int gained) {
        int returned = Math.min(gained, lentUnits.getOrDefault(item, 0));
        lentUnits.merge(item, -returned, Integer::sum);
        return returned;
    }

    private void markGrownSlots(InventoryContents<T> contents, T item, int newUnits) {
        List<Integer> grownSlots = IntStream.range(0, contents.storage().size())
                .filter(slot -> changedOnScreen || slot != handWhenChanged)
                .filter(slot -> growth(contents, item, slot) > 0)
                .boxed()
                .sorted(Comparator.comparingInt(slot -> growth(contents, item, slot)))
                .toList();

        int unmarked = newUnits;
        for (int slot : grownSlots) {
            if (unmarked <= 0) return;
            newSlots.add(slot);
            unmarked -= growth(contents, item, slot);
        }
    }

    private int growth(InventoryContents<T> contents, T item, int slot) {
        return contents.unitsOf(item, slot) - baseline.unitsOf(item, slot);
    }
}
