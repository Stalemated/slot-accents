package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.EnabledIf;
import com.stalemated.slotaccents.pickup.MarkCorner;
import com.stalemated.slotaccents.pickup.MarkIcon;

public class NewItemMarkSettings {
    @Comment("Marks the inventory slots that received new items")
    public boolean enabled = true;

    @Comment("DOT, GEM, EXCLAMATION or STAR. A resource pack can replace them in assets/slot_accents/textures/gui/new_item")
    @EnabledIf("newItemMarks.enabled")
    public MarkIcon icon = MarkIcon.DOT;

    @Comment("Also draws the mark in the hotbar")
    @EnabledIf("newItemMarks.enabled")
    public boolean hotbar = true;

    @Comment("Corner of the slot where the mark goes")
    @EnabledIf("newItemMarks.enabled")
    public MarkCorner corner = MarkCorner.TOP_LEFT;

    @Comment("Removes a mark when the mouse is over its slot")
    @EnabledIf("newItemMarks.enabled")
    public boolean clearOnHover = true;

    @Comment("Removes every mark when you close the inventory or a container")
    @EnabledIf("newItemMarks.enabled")
    public boolean clearOnClose = true;

    @Comment("Removes a mark when you select its slot in the hotbar")
    @EnabledIf("newItemMarks.enabled")
    public boolean clearOnSelect = true;
}
