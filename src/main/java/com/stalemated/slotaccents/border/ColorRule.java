package com.stalemated.slotaccents.border;

import com.stalemated.lib.config.annotation.Comment;
import net.minecraft.network.chat.TextColor;

import java.util.ArrayList;
import java.util.List;

public class ColorRule {
    @Comment("Items that get this color. One matching target is enough. Accepts item ids, #tags, namespace:*, rarity:epic, regex:pattern, and ! in front of any of them to reverse it")
    public List<String> targets = new ArrayList<>();

    @Comment("Border color, as #RRGGBB or a color name such as gold")
    public TextColor color = TextColor.fromRgb(0xFFAA00);

    public ColorRule() {
    }

    public ColorRule(List<String> targets, TextColor color) {
        this.targets = new ArrayList<>(targets);
        this.color = color;
    }
}
