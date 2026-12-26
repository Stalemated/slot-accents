package com.stalemated.slotaccents.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class SlotAccentsConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(
                SlotAccentsConfigScreen.builder(null, new InMemoryConfigManager<>(new SlotAccentsConfig(), SlotAccentsConfig::new, null)),
                Path.of(SlotAccentsConfigScreenTest.class.getResource("/assets/slot_accents/lang/en_us.json").toURI())
        );
    }
}
