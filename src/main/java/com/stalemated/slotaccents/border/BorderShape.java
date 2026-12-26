package com.stalemated.slotaccents.border;

import java.util.List;

public final class BorderShape {
    private static final float LINE = 0.93F;
    private static final float GLOW = LINE / 3.0F;

    public static final List<BorderPiece> LOW = List.of(
            new BorderPiece(0, 1, 1, 15, 0.0F, LINE),
            new BorderPiece(15, 1, 16, 15, 0.0F, LINE),
            new BorderPiece(0, 15, 16, 16, LINE, LINE),
            new BorderPiece(1, 1, 2, 15, 0.0F, GLOW),
            new BorderPiece(14, 1, 15, 15, 0.0F, GLOW),
            new BorderPiece(1, 14, 15, 15, GLOW, GLOW)
    );

    private BorderShape() {
    }
}
