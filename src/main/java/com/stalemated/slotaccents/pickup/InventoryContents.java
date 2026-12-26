package com.stalemated.slotaccents.pickup;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record InventoryContents<T>(List<SlotUnits<T>> storage, List<SlotUnits<T>> equipment) {
    Map<T, Integer> totals() {
        Map<T, Integer> totals = new HashMap<>();
        storage.forEach(slot -> totals.merge(slot.item(), slot.units(), Integer::sum));
        equipment.forEach(slot -> totals.merge(slot.item(), slot.units(), Integer::sum));
        return totals;
    }

    int unitsOf(T item, int storageSlot) {
        SlotUnits<T> slot = storage.get(storageSlot);
        return slot.item().equals(item) ? slot.units() : 0;
    }
}
