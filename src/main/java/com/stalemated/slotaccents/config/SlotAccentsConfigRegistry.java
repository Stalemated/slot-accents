package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.LocalConfigManager;
import com.stalemated.lib.config.SLibConfig;
import com.stalemated.slotaccents.SlotAccents;
import com.stalemated.slotaccents.border.ColorRules;

public final class SlotAccentsConfigRegistry {
    public static final LocalConfigManager<SlotAccentsConfig> CONFIG = SLibConfig.local(SlotAccents.MOD_ID, SlotAccentsConfig.class)
            .onLoad(SlotAccentsConfigRegistry::compileColorRules)
            .onChange(SlotAccentsConfigRegistry::compileColorRules)
            .build();

    private static ColorRules colorRules = ColorRules.NONE;

    private SlotAccentsConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }

    public static ColorRules colorRules() {
        return colorRules;
    }

    private static void compileColorRules(SlotAccentsConfig config) {
        colorRules = ColorRules.compile(config.borders.colorRules, SlotAccents.LOGGER::warn);
    }
}
