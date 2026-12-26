package com.stalemated.slotaccents.border;

import net.minecraft.world.item.ItemStack;

public final class TierifyTier {
    private static final String TIER_TAG = "Tiered";

    private TierifyTier() {
    }

    public static boolean colorsNameOf(ItemStack stack) {
        return stack.getTagElement(TIER_TAG) != null && stack.getTagElement(ItemStack.TAG_DISPLAY) == null;
    }
}
