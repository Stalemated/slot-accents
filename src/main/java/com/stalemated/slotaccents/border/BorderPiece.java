package com.stalemated.slotaccents.border;

public record BorderPiece(int left, int top, int right, int bottom, float topOpacity, float bottomOpacity) {
    static final float LINE = 0.93F;
    static final float GLOW = LINE / 3.0F;
    private static final int SLOT_SIZE = 16;

    BorderPiece withoutCorners() {
        if (right - left < SLOT_SIZE) return this;
        return new BorderPiece(left + 1, top, right - 1, bottom, topOpacity, bottomOpacity);
    }
}
