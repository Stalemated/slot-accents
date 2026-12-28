package com.stalemated.slotaccents.config;

import com.stalemated.lib.compat.yacl.builder.EntryScreens;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.slotaccents.SlotAccents;
import com.stalemated.slotaccents.border.ColorRule;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SlotAccentsConfigScreen {
    private SlotAccentsConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, SlotAccentsConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<SlotAccentsConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("slot_accents.config.title"), SlotAccents.MOD_ID)
                .category(config, "borders", tab -> tab.group("borders", borders -> borders.includePrefix("borders")))
                .category(config, "new_item_marks", tab -> tab.group("new_item_marks", marks -> marks.includePrefix("newItemMarks")))
                .category(config, "color_rules", tab -> tab
                        .label("color_rules")
                        .nestedListScreens("borders.colorRules", "color_rule", colorRuleScreens()));
    }

    private static EntryScreens<ColorRule> colorRuleScreens() {
        return EntryScreens.of(ColorRule.class, rule -> Component.literal(rule.name).withStyle(style -> style.withColor(rule.color)))
                .withSummary(rule -> Component.translatable("slot_accents.option.color_rule.item_count", rule.targets.size()))
                .withContents(tab -> tab
                        .group("rule", fields -> fields.include("name", "color"))
                        .listOption("targets"));
    }
}
