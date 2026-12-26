package com.stalemated.slotaccents.client;

import com.stalemated.slotaccents.border.BorderPiece;
import com.stalemated.slotaccents.config.BorderSettings;
import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public final class SlotAccentPainter {
    private static final int BEHIND_ITEM = 143;
    private static final int OVER_ITEM = 190;

    private static ItemStack decoratedStack = ItemStack.EMPTY;

    private SlotAccentPainter() {
    }

    public static void drawUnderItem(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (!borders().overItem) drawBorder(graphics, stack, x, y, BEHIND_ITEM);
    }

    public static void drawUnderHotbarItem(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (borders().hotbar) drawUnderItem(graphics, stack, x, y);
    }

    public static void decorateItem(ItemStack stack, Runnable decorations) {
        decoratedStack = stack;
        try {
            decorations.run();
        } finally {
            decoratedStack = ItemStack.EMPTY;
        }
    }

    public static void decorateHotbarItem(ItemStack stack, Runnable decorations) {
        decorateItem(borders().hotbar ? stack : ItemStack.EMPTY, decorations);
    }

    public static void drawOverDecoratedItem(GuiGraphics graphics, int x, int y) {
        if (borders().overItem) drawBorder(graphics, decoratedStack, x, y, OVER_ITEM);
    }

    private static void drawBorder(GuiGraphics graphics, ItemStack stack, int x, int y, int z) {
        BorderSettings borders = borders();
        if (stack.isEmpty() || !borders.enabled) return;

        SlotColors.of(stack).ifPresent(color -> {
            drawPieces(graphics, borders.shape.lines(borders.roundedCorners), x, y, z, color);
            if (borders.glow) drawPieces(graphics, borders.shape.glow(), x, y, z, color);
        });
    }

    private static void drawPieces(GuiGraphics graphics, List<BorderPiece> pieces, int x, int y, int z, int color) {
        for (BorderPiece piece : pieces) {
            graphics.fillGradient(
                    x + piece.left(), y + piece.top(), x + piece.right(), y + piece.bottom(), z,
                    withOpacity(color, piece.topOpacity()), withOpacity(color, piece.bottomOpacity())
            );
        }
    }

    private static int withOpacity(int color, float opacity) {
        return Math.round(opacity * 255.0F) << 24 | color;
    }

    private static BorderSettings borders() {
        return SlotAccentsConfigRegistry.CONFIG.get().borders;
    }
}
