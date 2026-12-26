package com.stalemated.slotaccents.pickup;

public final class ContainerVisit {
    private boolean inProgress;

    public boolean endsWith(boolean screenOpen, boolean containerOpen) {
        boolean ended = inProgress && !screenOpen;
        inProgress = containerOpen || inProgress && screenOpen;
        return ended;
    }
}
