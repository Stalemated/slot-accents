package com.stalemated.slotaccents.config;

import com.stalemated.lib.config.LocalConfigManager;
import com.stalemated.lib.config.SLibConfig;
import com.stalemated.slotaccents.border.ColorRule;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ColorRulesFileTest {
    private static final String TWO_RULES = """
            {
                "borders": {
                    "colorRules": [
                        {
                            "name": "Swords",
                            "targets": ["#minecraft:swords", "regex:.*_greatsword"],
                            "color": "gold"
                        },
                        {
                            "name": "Artifacts",
                            "targets": ["prominent:azhar"],
                            "color": "#E8664F"
                        }
                    ]
                }
            }
            """;

    @TempDir
    Path configFolder;

    @Test
    void theRulesKeepTheOrderOfTheFileAfterSaving() throws Exception {
        Path file = Files.writeString(configFolder.resolve("slot_accents.json5"), TWO_RULES);
        LocalConfigManager<SlotAccentsConfig> config = SLibConfig.local("slot_accents", SlotAccentsConfig.class).configPath(file).register();

        config.modify(changed -> changed.borders.glow = false);
        config.reload();

        List<ColorRule> rules = config.get().borders.colorRules;
        assertEquals(List.of("Swords", "Artifacts"), rules.stream().map(rule -> rule.name).toList());
        assertEquals(List.of("#minecraft:swords", "regex:.*_greatsword"), rules.get(0).targets);
        assertEquals(0xFFAA00, rules.get(0).color.getValue());
        assertEquals(0xE8664F, rules.get(1).color.getValue());
    }
}
