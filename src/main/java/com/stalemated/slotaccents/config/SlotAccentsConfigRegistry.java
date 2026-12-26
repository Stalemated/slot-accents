package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.SyncedConfigManager;
import com.stalemated.slotaccents.SlotAccents;

public final class SlotAccentsConfigRegistry {
    public static final SyncedConfigManager<SlotAccentsConfig> CONFIG = SLibConfig.synced(SlotAccents.MOD_ID, SlotAccentsConfig.class).build();

    private SlotAccentsConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
