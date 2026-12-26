package com.stalemated.slotaccents.pickup;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContainerVisitTest {
    private final ContainerVisit visit = new ContainerVisit();

    @Test
    void closingAContainerEndsTheVisitOnce() {
        assertFalse(seeContainer());
        assertTrue(seeNoScreen());
        assertFalse(seeNoScreen());
    }

    @Test
    void aRecipeScreenOverAContainerDoesNotEndTheVisit() {
        seeContainer();

        assertFalse(seeOtherScreen());
        assertFalse(seeContainer());
        assertTrue(seeNoScreen());
    }

    @Test
    void closingTheChatIsNotTheEndOfAVisit() {
        seeOtherScreen();

        assertFalse(seeNoScreen());
    }

    private boolean seeContainer() {
        return visit.endsWith(true, true);
    }

    private boolean seeOtherScreen() {
        return visit.endsWith(true, false);
    }

    private boolean seeNoScreen() {
        return visit.endsWith(false, false);
    }
}
