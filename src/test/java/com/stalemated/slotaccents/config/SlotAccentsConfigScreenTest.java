package com.stalemated.slotaccents.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import com.stalemated.slotaccents.border.ColorRule;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class SlotAccentsConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        assertScreenBuilds(new SlotAccentsConfig());
    }

    @Test
    void theConfigScreenBuildsWithAColorRule() throws Exception {
        SlotAccentsConfig config = new SlotAccentsConfig();
        config.borders.colorRules.put("Artifacts", new ColorRule());

        assertScreenBuilds(config);
    }

    private static void assertScreenBuilds(SlotAccentsConfig config) throws Exception {
        SLibTesting.assertScreenBuilds(
                SlotAccentsConfigScreen.builder(null, new InMemoryConfigManager<>(config, SlotAccentsConfig::new, null)),
                Path.of(SlotAccentsConfigScreenTest.class.getResource("/assets/slot_accents/lang/en_us.json").toURI())
        );
    }
}
