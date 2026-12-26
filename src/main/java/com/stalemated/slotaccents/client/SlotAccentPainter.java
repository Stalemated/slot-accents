package com.stalemated.slotaccents.client;

import com.stalemated.slotaccents.border.BorderPiece;
import com.stalemated.slotaccents.border.BorderShape;
import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public final class SlotAccentPainter {
    private static final int BEHIND_ITEM = 143;

    private SlotAccentPainter() {
    }

    public static void drawUnderItem(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (stack.isEmpty() || !SlotAccentsConfigRegistry.CONFIG.get().borders.enabled) return;

        SlotColors.of(stack).ifPresent(color -> drawBorder(graphics, x, y, color));
    }

    private static void drawBorder(GuiGraphics graphics, int x, int y, int color) {
        for (BorderPiece piece : BorderShape.LOW) {
            graphics.fillGradient(
                    x + piece.left(), y + piece.top(), x + piece.right(), y + piece.bottom(), BEHIND_ITEM,
                    withOpacity(color, piece.topOpacity()), withOpacity(color, piece.bottomOpacity())
            );
        }
    }

    private static int withOpacity(int color, float opacity) {
        return Math.round(opacity * 255.0F) << 24 | color;
    }
}
