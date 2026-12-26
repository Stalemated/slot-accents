package com.stalemated.slotaccents.border;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BorderShapeTest {
    private static final double CAPTURE_TOLERANCE = 0.02;
    private static final double ROUNDING = 0.0001;
    private static final double LINE = 0.93;
    private static final double GLOW = 0.31;

    @Test
    void theLowShapeMatchesTheReferenceCapture() {
        List<BorderPiece> low = withGlow(BorderShape.LOW);

        assertOpacity(0.00, low, 0, 0);
        assertOpacity(0.17, low, 0, 3);
        assertOpacity(0.44, low, 0, 7);
        assertOpacity(0.71, low, 0, 11);
        assertOpacity(LINE, low, 0, 15);
        assertOpacity(LINE, low, 8, 15);
        assertOpacity(0.15, low, 1, 7);
        assertOpacity(0.00, low, 2, 7);
        assertOpacity(0.00, low, 8, 7);
        assertOpacity(GLOW, low, 8, 14);
        assertOpacity(0.52, low, 1, 14);
    }

    @Test
    void theFullShapeHasFourEvenLines() {
        List<BorderPiece> full = withGlow(BorderShape.FULL);

        for (int step = 0; step < 16; step++) {
            assertOpacity(LINE, full, step, 0);
            assertOpacity(LINE, full, step, 15);
            assertOpacity(LINE, full, 0, step);
            assertOpacity(LINE, full, 15, step);
        }
    }

    @Test
    void theFullShapeGlowsEvenlyInsideItsLines() {
        List<BorderPiece> full = withGlow(BorderShape.FULL);

        for (int step = 1; step < 15; step++) {
            assertOpacity(GLOW, full, step, 1);
            assertOpacity(GLOW, full, step, 14);
            assertOpacity(GLOW, full, 1, step);
            assertOpacity(GLOW, full, 14, step);
        }
        assertOpacity(0.00, full, 2, 2);
        assertOpacity(0.00, full, 8, 8);
    }

    @ParameterizedTest
    @EnumSource
    void bothSidesAreTheSame(BorderShape shape) {
        List<BorderPiece> pieces = withGlow(shape);

        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 8; x++) {
                assertEquals(opacityAt(pieces, x, y), opacityAt(pieces, 15 - x, y), ROUNDING, "column " + x + ", row " + y);
            }
        }
    }

    @ParameterizedTest
    @EnumSource
    void withoutGlowOnlyTheOuterPixelsAreDrawn(BorderShape shape) {
        for (int y = 1; y < 15; y++) {
            for (int x = 1; x < 15; x++) {
                assertEquals(0.0, opacityAt(shape.lines(false), x, y), ROUNDING, "column " + x + ", row " + y);
            }
        }
    }

    @ParameterizedTest
    @EnumSource
    void roundedCornersOnlyRemoveTheCornerPixels(BorderShape shape) {
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                boolean corner = (x == 0 || x == 15) && (y == 0 || y == 15);
                double expected = corner ? 0.0 : opacityAt(shape.lines(false), x, y);
                assertEquals(expected, opacityAt(shape.lines(true), x, y), ROUNDING, "column " + x + ", row " + y);
            }
        }
    }

    private static List<BorderPiece> withGlow(BorderShape shape) {
        return Stream.concat(shape.lines(false).stream(), shape.glow().stream()).toList();
    }

    private static void assertOpacity(double expected, List<BorderPiece> pieces, int x, int y) {
        assertEquals(expected, opacityAt(pieces, x, y), CAPTURE_TOLERANCE, "column " + x + ", row " + y);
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
