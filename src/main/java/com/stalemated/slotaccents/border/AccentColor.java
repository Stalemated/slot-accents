package com.stalemated.slotaccents.border;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import org.jetbrains.annotations.Nullable;

import java.util.OptionalInt;

public final class AccentColor {
    private static final int WHITE = 0xFFFFFF;

    private AccentColor() {
    }

    public static OptionalInt of(Component hoverName, boolean tiered, Style rarityStyle, ColorSource source, boolean showForCommon) {
        TextColor tierColor = tiered ? hoverName.getStyle().getColor() : null;
        TextColor color = tierColor != null ? tierColor : colorFrom(source, hoverName, rarityStyle);
        if (color != null && color.getValue() != WHITE) return OptionalInt.of(color.getValue());
        return showForCommon ? OptionalInt.of(WHITE) : OptionalInt.empty();
    }

    @Nullable
    private static TextColor colorFrom(ColorSource source, Component hoverName, Style rarityStyle) {
        return switch (source) {
            case NAME -> NameColor.ofFirstVisibleCharacter(Component.empty().append(hoverName).withStyle(rarityStyle));
            case RARITY -> rarityStyle.getColor();
        };
    }
}
