package com.stalemated.slotaccents.border;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.OptionalInt;

public final class AccentColor {
    private static final int WHITE = 0xFFFFFF;

    private AccentColor() {
    }

    public static OptionalInt of(Component hoverName, Style rarityStyle, ColorSource source, boolean showForCommon) {
        TextColor color = switch (source) {
            case NAME -> NameColor.ofFirstVisibleCharacter(Component.empty().append(hoverName).withStyle(rarityStyle));
            case RARITY -> rarityStyle.getColor();
        };
        if (color != null && color.getValue() != WHITE) return OptionalInt.of(color.getValue());
        return showForCommon ? OptionalInt.of(WHITE) : OptionalInt.empty();
    }
}
