package com.stalemated.slotaccents.border;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BorderShapeTest {
    private static final double CAPTURE_TOLERANCE = 0.02;

    @Test
    void theLowShapeMatchesTheReferenceCapture() {
        assertOpacity(0.00, 0, 0);
        assertOpacity(0.17, 0, 3);
        assertOpacity(0.44, 0, 7);
        assertOpacity(0.71, 0, 11);
        assertOpacity(0.93, 0, 15);
        assertOpacity(0.93, 8, 15);
        assertOpacity(0.15, 1, 7);
        assertOpacity(0.00, 2, 7);
        assertOpacity(0.00, 8, 7);
        assertOpacity(0.31, 8, 14);
        assertOpacity(0.52, 1, 14);
    }

    @Test
    void theLowShapeIsTheSameOnBothSides() {
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 8; x++) {
                assertEquals(opacityAt(BorderShape.LOW, x, y), opacityAt(BorderShape.LOW, 15 - x, y), 0.0001, "column " + x + ", row " + y);
            }
        }
    }

    private static void assertOpacity(double expected, int x, int y) {
        assertEquals(expected, opacityAt(BorderShape.LOW, x, y), CAPTURE_TOLERANCE, "column " + x + ", row " + y);
    }

    private static double opacityAt(List<BorderPiece> pieces, int x, int y) {
        double seenThrough = 1.0;
        for (BorderPiece piece : pieces) {
            if (x < piece.left() || x >= piece.right() || y < piece.top() || y >= piece.bottom()) continue;
            double progress = (y + 0.5 - piece.top()) / (piece.bottom() - piece.top());
            seenThrough *= 1.0 - (piece.topOpacity() + (piece.bottomOpacity() - piece.topOpacity()) * progress);
        }
        return 1.0 - seenThrough;
    }
}
