package com.stalemated.slotaccents.config;

import com.stalemated.lib.compat.yacl.builder.YaclCategoryBuilder;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.slotaccents.SlotAccents;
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
                .category(config, "general", YaclCategoryBuilder::autoGenerate);
    }
}
