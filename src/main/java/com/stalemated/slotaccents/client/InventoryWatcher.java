package com.stalemated.slotaccents.client;

import com.stalemated.slotaccents.pickup.InventoryContents;
import com.stalemated.slotaccents.pickup.NewItemTracker;
import com.stalemated.slotaccents.pickup.SlotUnits;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.OptionalInt;

public final class InventoryWatcher {
    private static NewItemTracker<Item> tracker = new NewItemTracker<>();
    private static LocalPlayer watchedPlayer;

    private InventoryWatcher() {
    }

    public static void tick(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (player != watchedPlayer) startOver(player);
        if (player == null || !hasServerContents(player)) return;

        InventoryContents<Item> contents = read(player.getInventory(), player.inventoryMenu);
        if (minecraft.screen instanceof CreativeModeInventoryScreen) {
            tracker.adopt(contents);
            return;
        }

        OptionalInt openMenu = minecraft.screen == null ? OptionalInt.empty() : OptionalInt.of(player.containerMenu.containerId);
        tracker.tick(contents, player.getInventory().selected, openMenu);
    }

    private static void startOver(LocalPlayer player) {
        watchedPlayer = player;
        tracker = new NewItemTracker<>();
    }

    private static boolean hasServerContents(LocalPlayer player) {
        return player.inventoryMenu.getStateId() != 0;
    }

    static InventoryContents<Item> read(Inventory inventory, InventoryMenu menu) {
        List<SlotUnits<Item>> storage = inventory.items.stream().map(InventoryWatcher::unitsIn).toList();
        List<SlotUnits<Item>> equipment = menu.slots.stream()
                .skip(InventoryMenu.ARMOR_SLOT_START)
                .filter(slot -> !isStorage(slot, inventory))
                .map(slot -> unitsIn(slot.getItem()))
                .toList();
        return new InventoryContents<>(storage, equipment);
    }

    private static boolean isStorage(Slot slot, Inventory inventory) {
        return slot.container == inventory && slot.getContainerSlot() < Inventory.INVENTORY_SIZE;
    }

    private static SlotUnits<Item> unitsIn(ItemStack stack) {
        return new SlotUnits<>(stack.getItem(), stack.getCount());
    }
}
