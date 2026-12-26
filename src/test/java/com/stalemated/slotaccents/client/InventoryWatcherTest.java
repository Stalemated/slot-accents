package com.stalemated.slotaccents.client;

import com.stalemated.slotaccents.pickup.InventoryContents;
import com.stalemated.slotaccents.pickup.SlotUnits;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InventoryWatcherTest {
    private static final int FIRST_GRID_SLOT = InventoryMenu.CRAFT_SLOT_START;
    private static final int HELMET = 39;

    private final Inventory inventory = new Inventory(null);

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void storageFollowsTheSlotNumbersOfTheInventory() {
        inventory.setItem(0, new ItemStack(Items.TORCH, 12));
        inventory.setItem(35, new ItemStack(Items.APPLE, 3));

        List<SlotUnits<Item>> storage = read(new InventoryMenu(inventory, false, null)).storage();

        assertEquals(36, storage.size());
        assertEquals(new SlotUnits<>(Items.TORCH, 12), storage.get(0));
        assertEquals(new SlotUnits<>(Items.APPLE, 3), storage.get(35));
    }

    @Test
    void equipmentIsTheArmorTheOffhandAndTheSlotsOfOtherMods() {
        inventory.setItem(HELMET, new ItemStack(Items.IRON_HELMET));
        inventory.setItem(Inventory.SLOT_OFFHAND, new ItemStack(Items.SHIELD));
        InventoryMenu menu = menuThatCraftsNothing();
        menu.getSlot(FIRST_GRID_SLOT).container.setItem(0, new ItemStack(Items.STICK));
        menu.slots.add(new Slot(new SimpleContainer(new ItemStack(Items.GOLD_NUGGET)), 0, 0, 0));

        List<Item> worn = read(menu).equipment().stream().filter(slot -> slot.units() > 0).map(SlotUnits::item).toList();

        assertEquals(List.of(Items.IRON_HELMET, Items.SHIELD, Items.GOLD_NUGGET), worn);
    }

    @Test
    void damageAndEnchantmentsDoNotChangeTheContents() {
        InventoryMenu menu = new InventoryMenu(inventory, false, null);
        ItemStack sword = new ItemStack(Items.IRON_SWORD);
        inventory.setItem(4, sword);
        InventoryContents<Item> untouched = read(menu);

        sword.setDamageValue(20);
        sword.enchant(Enchantments.SHARPNESS, 3);

        assertEquals(untouched, read(menu));
        assertEquals(new SlotUnits<>(Items.IRON_SWORD, 1), read(menu).storage().get(4));
    }

    private InventoryMenu menuThatCraftsNothing() {
        return new InventoryMenu(inventory, false, null) {
            @Override
            public void slotsChanged(Container grid) {
            }
        };
    }

    private InventoryContents<Item> read(InventoryMenu menu) {
        return InventoryWatcher.read(inventory, menu);
    }
}
