package com.stalemated.slotaccents.pickup;

import com.stalemated.lib.config.annotation.SharedEnumNames;

@SharedEnumNames("slot_accents.mark_corner")
public enum MarkCorner {
    TOP_LEFT(0, 0),
    TOP_RIGHT(MarkCorner.FAR_SIDE, 0),
    BOTTOM_LEFT(0, MarkCorner.FAR_SIDE),
    BOTTOM_RIGHT(MarkCorner.FAR_SIDE, MarkCorner.FAR_SIDE);

    private static final int FAR_SIDE = 16 - MarkIcon.SIZE;

    private final int left;
    private final int top;

    MarkCorner(int left, int top) {
        this.left = left;
        this.top = top;
    }

    public int left() {
        return left;
    }

    public int top() {
        return top;
    }
}
