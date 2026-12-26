package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.EnabledIf;
import com.stalemated.slotaccents.border.BorderShape;
import com.stalemated.slotaccents.border.ColorSource;

public class BorderSettings {
    @Comment("Draws a colored border on slots that hold an item")
    public boolean enabled = true;

    @Comment("Also draws the border in the hotbar and on the offhand slot next to it")
    @EnabledIf("borders.enabled")
    public boolean hotbar = true;

    @Comment("Where the color comes from. NAME uses the first color of the item's name, as its tooltip shows it. RARITY only uses the item's rarity")
    @EnabledIf("borders.enabled")
    public ColorSource colorSource = ColorSource.NAME;

    @Comment("Draws a white border on items with a white name or no color, such as common items")
    @EnabledIf("borders.enabled")
    public boolean showForCommon = false;

    @Comment("LOW has a line at the bottom and sides that fade out toward the top. FULL has four solid lines")
    @EnabledIf("borders.enabled")
    public BorderShape shape = BorderShape.LOW;

    @Comment("Leaves out the corner pixels of the border")
    @EnabledIf("borders.enabled")
    public boolean roundedCorners = false;

    @Comment("Adds a soft glow inside the border")
    @EnabledIf("borders.enabled")
    public boolean glow = true;

    @Comment("Draws the border over the item instead of behind it. The item count and the durability bar stay on top")
    @EnabledIf("borders.enabled")
    public boolean overItem = false;
}
