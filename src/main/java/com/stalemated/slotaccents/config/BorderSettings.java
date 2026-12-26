package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.EnabledIf;
import com.stalemated.slotaccents.border.ColorSource;

public class BorderSettings {
    @Comment("Draws a colored border on slots that hold an item")
    public boolean enabled = true;

    @Comment("Where the color comes from. NAME uses the first color of the item's name, as its tooltip shows it. RARITY only uses the item's rarity")
    @EnabledIf("borders.enabled")
    public ColorSource colorSource = ColorSource.NAME;
}
