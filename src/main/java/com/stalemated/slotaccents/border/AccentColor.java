package com.stalemated.slotaccents.border;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.OptionalInt;

public final class AccentColor {
    private static final int WHITE = 0xFFFFFF;

    private AccentColor() {
    }

    public static OptionalInt of(Component hoverName, Style rarityStyle, ColorSource source) {
        TextColor color = switch (source) {
            case NAME -> NameColor.ofFirstVisibleCharacter(Component.empty().append(hoverName).withStyle(rarityStyle));
            case RARITY -> rarityStyle.getColor();
        };
        return color == null || color.getValue() == WHITE ? OptionalInt.empty() : OptionalInt.of(color.getValue());
    }
}
