package com.stalemated.slotaccents.client;

import com.stalemated.slotaccents.border.AccentColor;
import com.stalemated.slotaccents.border.TierifyTier;
import com.stalemated.slotaccents.config.BorderSettings;
import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.ItemStack;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.OptionalInt;

public final class SlotColors {
    private static final Map<ItemStack, OptionalInt> COLORS_THIS_TICK = new IdentityHashMap<>();

    private SlotColors() {
    }

    static OptionalInt of(ItemStack stack) {
        return COLORS_THIS_TICK.computeIfAbsent(stack, SlotColors::resolve);
    }

    public static void forget() {
        COLORS_THIS_TICK.clear();
    }

    private static OptionalInt resolve(ItemStack stack) {
        OptionalInt ruleColor = SlotAccentsConfigRegistry.colorRules().colorOf(stack);
        if (ruleColor.isPresent()) return ruleColor;

        BorderSettings borders = SlotAccentsConfigRegistry.CONFIG.get().borders;
        boolean tiered = borders.tierColor && TierifyTier.colorsNameOf(stack);
        Style rarityStyle = Style.EMPTY.withColor(stack.getRarity().color);
        return AccentColor.of(stack.getHoverName(), tiered, rarityStyle, borders.colorSource, borders.showForCommon);
    }
}
