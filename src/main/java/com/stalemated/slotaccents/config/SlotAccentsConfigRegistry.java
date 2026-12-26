package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.LocalConfigManager;
import com.stalemated.lib.config.SLibConfig;
import com.stalemated.slotaccents.SlotAccents;

public final class SlotAccentsConfigRegistry {
    public static final LocalConfigManager<SlotAccentsConfig> CONFIG = SLibConfig.local(SlotAccents.MOD_ID, SlotAccentsConfig.class).build();

    private SlotAccentsConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
