package com.stalemated.slotaccents.border;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.StringDecomposer;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.atomic.AtomicReference;

final class NameColor {
    private NameColor() {
    }

    @Nullable
    static TextColor ofFirstVisibleCharacter(Component name) {
        AtomicReference<TextColor> color = new AtomicReference<>();
        StringDecomposer.iterateFormatted(name, Style.EMPTY, (index, style, codePoint) -> {
            if (Character.isWhitespace(codePoint)) return true;

            color.set(style.getColor());
            return false;
        });
        return color.get();
    }
}
