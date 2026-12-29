package com.stalemated.slotaccents.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.stalemated.slotaccents.border.BorderPiece;
import com.stalemated.slotaccents.config.BorderSettings;
import com.stalemated.slotaccents.config.NewItemMarkSettings;
import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import com.stalemated.slotaccents.pickup.MarkIcon;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public final class SlotAccentPainter {
    private static final int BEHIND_ITEM = 143;
    private static final int OVER_ITEM = 190;
    private static final int OVER_BORDER = 195;
    private static final long MARK_STEP_MILLIS = 500;

    private static ItemStack borderedStack = ItemStack.EMPTY;
    private static ItemStack markedStack = ItemStack.EMPTY;

    private SlotAccentPainter() {
    }

    public static void drawUnderItem(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (!borders().overItem) drawBorder(graphics, stack, x, y, BEHIND_ITEM);
    }

    public static void drawUnderHotbarItem(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (borders().hotbar) drawUnderItem(graphics, stack, x, y);
    }

    public static void decorateItem(ItemStack stack, Runnable decorations) {
        decorate(stack, stack, decorations);
    }

    public static void decorateHotbarItem(ItemStack stack, Runnable decorations) {
        decorate(borders().hotbar ? stack : ItemStack.EMPTY, marks().hotbar ? stack : ItemStack.EMPTY, decorations);
    }

    public static void drawOverDecoratedItem(GuiGraphics graphics, int x, int y) {
        if (borders().overItem) drawBorder(graphics, borderedStack, x, y, OVER_ITEM);
        if (InventoryWatcher.isNew(markedStack)) drawMark(graphics, x, y);
    }

    private static void decorate(ItemStack bordered, ItemStack marked, Runnable decorations) {
        borderedStack = bordered;
        markedStack = marked;
        try {
            decorations.run();
        } finally {
            borderedStack = ItemStack.EMPTY;
            markedStack = ItemStack.EMPTY;
        }
    }

    private static void drawBorder(GuiGraphics graphics, ItemStack stack, int x, int y, int z) {
        BorderSettings borders = borders();
        if (stack.isEmpty() || !borders.enabled) return;

        SlotColors.of(stack).ifPresent(color -> graphics.drawManaged(() -> {
            drawPieces(graphics, borders.shape.lines(borders.roundedCorners), x, y, z, color);
            if (borders.glow) drawPieces(graphics, borders.shape.glow(), x, y, z, color);
        }));
    }

    private static void drawPieces(GuiGraphics graphics, List<BorderPiece> pieces, int x, int y, int z, int color) {
        for (BorderPiece piece : pieces) {
            graphics.fillGradient(
                    x + piece.left(), y + piece.top(), x + piece.right(), y + piece.bottom(), z,
                    withOpacity(color, piece.topOpacity()), withOpacity(color, piece.bottomOpacity())
            );
        }
    }

    private static void drawMark(GuiGraphics graphics, int x, int y) {
        NewItemMarkSettings marks = marks();
        int lift = (int) (Util.getMillis() / MARK_STEP_MILLIS % 2);
        RenderSystem.enableBlend();
        graphics.blit(
                marks.icon.texture(), x + marks.corner.left(), y + marks.corner.top() - lift, OVER_BORDER,
                0.0F, 0.0F, MarkIcon.SIZE, MarkIcon.SIZE, MarkIcon.SIZE, MarkIcon.SIZE
        );
        RenderSystem.disableBlend();
    }

    private static int withOpacity(int color, float opacity) {
        return Math.round(opacity * 255.0F) << 24 | color;
    }

    private static BorderSettings borders() {
        return SlotAccentsConfigRegistry.CONFIG.get().borders;
    }

    private static NewItemMarkSettings marks() {
        return SlotAccentsConfigRegistry.CONFIG.get().newItemMarks;
    }
}
