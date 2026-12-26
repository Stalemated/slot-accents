package com.stalemated.slotaccents.config;

import com.stalemated.lib.compat.yacl.builder.NestListBinding;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.slotaccents.SlotAccents;
import com.stalemated.slotaccents.border.ColorRule;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class SlotAccentsConfigScreen {
    private static final String COLOR_RULES = "borders.colorRules";

    private SlotAccentsConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, SlotAccentsConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<SlotAccentsConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("slot_accents.config.title"), SlotAccents.MOD_ID)
                .category(config, "borders", tab -> tab.group("borders", borders -> borders.includePrefix("borders")))
                .category(config, "color_rules", tab -> tab
                        .label("color_rules")
                        .nestedMap(COLOR_RULES)
                        .nestedMapLists(COLOR_RULES, targetsOfEachRule()))
                .category(config, "new_item_marks", tab -> tab.group("new_item_marks", marks -> marks.includePrefix("newItemMarks")));
    }

    private static NestListBinding<ColorRule> targetsOfEachRule() {
        return NestListBinding.of((ColorRule rule) -> rule.targets, (ColorRule rule, List<String> targets) -> rule.targets = targets)
                .withEntryNames(name -> Component.translatable("slot_accents.option.borders.color_rules.targets_of", name))
                .withDescription(Component.translatable("slot_accents.option.borders.color_rules.targets.desc"));
    }
}
