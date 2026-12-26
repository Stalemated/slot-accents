package com.stalemated.slotaccents.client;

import com.stalemated.slotaccents.config.NewItemMarkSettings;
import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import com.stalemated.slotaccents.pickup.ContainerVisit;
import com.stalemated.slotaccents.pickup.InventoryContents;
import com.stalemated.slotaccents.pickup.NewItemTracker;
import com.stalemated.slotaccents.pickup.SlotUnits;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.OptionalInt;

public final class InventoryWatcher {
    private static final ContainerVisit VISIT = new ContainerVisit();

    private static NewItemTracker<Item> tracker = new NewItemTracker<>();
    private static LocalPlayer watchedPlayer;

    private InventoryWatcher() {
    }

    public static void tick(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        boolean enabled = marks().enabled;
        if (player != watchedPlayer || !enabled) startOver(player);
        if (player == null || !enabled || !hasServerContents(player)) return;

        track(player, minecraft.screen);
        clearSeenMarks(player.getInventory().selected, minecraft.screen);
    }

    public static boolean isNew(ItemStack stack) {
        return markedSlotOf(stack).isPresent();
    }

    public static void clearHovered(@Nullable Slot slot) {
        if (slot != null && marks().clearOnHover) markedSlotOf(slot.getItem()).ifPresent(tracker::clear);
    }

    private static void track(LocalPlayer player, @Nullable Screen screen) {
        InventoryContents<Item> contents = read(player.getInventory(), player.inventoryMenu);
        if (screen instanceof CreativeModeInventoryScreen) {
            tracker.adopt(contents);
            return;
        }

        OptionalInt openMenu = screen == null ? OptionalInt.empty() : OptionalInt.of(player.containerMenu.containerId);
        tracker.tick(contents, player.getInventory().selected, openMenu);
    }

    private static void clearSeenMarks(int selectedSlot, @Nullable Screen screen) {
        boolean visitEnded = VISIT.endsWith(screen != null, screen instanceof AbstractContainerScreen);
        if (visitEnded && marks().clearOnClose) tracker.clearAll();
        if (screen == null && marks().clearOnSelect) tracker.clear(selectedSlot);
    }

    private static OptionalInt markedSlotOf(ItemStack stack) {
        if (stack.isEmpty()) return OptionalInt.empty();
        return tracker.newSlots().stream()
                .mapToInt(Integer::intValue)
                .filter(slot -> watchedPlayer.getInventory().items.get(slot) == stack)
                .findFirst();
    }

    private static void startOver(@Nullable LocalPlayer player) {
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

    private static NewItemMarkSettings marks() {
        return SlotAccentsConfigRegistry.CONFIG.get().newItemMarks;
    }
}
