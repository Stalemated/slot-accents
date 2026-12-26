package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.Nest;

public class SlotAccentsConfig {
    @Comment("Slot borders")
    @Nest
    public BorderSettings borders = new BorderSettings();

    @Comment("Marks on slots with new items")
    @Nest
    public NewItemMarkSettings newItemMarks = new NewItemMarkSettings();
}
