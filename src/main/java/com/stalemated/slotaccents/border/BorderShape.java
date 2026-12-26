package com.stalemated.slotaccents.border;

import com.stalemated.lib.config.annotation.SharedEnumNames;

import java.util.List;

import static com.stalemated.slotaccents.border.BorderPiece.GLOW;
import static com.stalemated.slotaccents.border.BorderPiece.LINE;

@SharedEnumNames("slot_accents.border_shape")
public enum BorderShape {
    LOW(
            List.of(
                    new BorderPiece(0, 1, 1, 15, 0.0F, LINE),
                    new BorderPiece(15, 1, 16, 15, 0.0F, LINE),
                    new BorderPiece(0, 15, 16, 16, LINE, LINE)
            ),
            List.of(
                    new BorderPiece(1, 1, 2, 15, 0.0F, GLOW),
                    new BorderPiece(14, 1, 15, 15, 0.0F, GLOW),
                    new BorderPiece(1, 14, 15, 15, GLOW, GLOW)
            )
    ),
    FULL(
            List.of(
                    new BorderPiece(0, 0, 16, 1, LINE, LINE),
                    new BorderPiece(0, 1, 1, 15, LINE, LINE),
                    new BorderPiece(15, 1, 16, 15, LINE, LINE),
                    new BorderPiece(0, 15, 16, 16, LINE, LINE)
            ),
            List.of(
                    new BorderPiece(1, 1, 15, 2, GLOW, GLOW),
                    new BorderPiece(1, 2, 2, 14, GLOW, GLOW),
                    new BorderPiece(14, 2, 15, 14, GLOW, GLOW),
                    new BorderPiece(1, 14, 15, 15, GLOW, GLOW)
            )
    );

    private final List<BorderPiece> squareLines;
    private final List<BorderPiece> roundedLines;
    private final List<BorderPiece> glow;

    BorderShape(List<BorderPiece> lines, List<BorderPiece> glow) {
        this.squareLines = lines;
        this.roundedLines = lines.stream().map(BorderPiece::withoutCorners).toList();
        this.glow = glow;
    }

    public List<BorderPiece> lines(boolean roundedCorners) {
        return roundedCorners ? roundedLines : squareLines;
    }

    public List<BorderPiece> glow() {
        return glow;
    }
}
