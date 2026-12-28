package com.stalemated.slotaccents.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.lib.config.InMemoryConfigManager;
import com.stalemated.slotaccents.border.ColorRule;
import dev.isxander.yacl3.api.ButtonOption;
import dev.isxander.yacl3.api.ConfigCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SlotAccentsConfigScreenTest {
    private static final TextColor ORANGE = TextColor.fromRgb(0xE8664F);

    private final ConfigManager<SlotAccentsConfig> config = new InMemoryConfigManager<>(new SlotAccentsConfig(), SlotAccentsConfig::new, null);

    @Test
    void theConfigScreenBuildsWithoutColorRules() throws Exception {
        SLibTesting.assertScreenBuilds(SlotAccentsConfigScreen.builder(null, config), englishTexts());
    }

    @Test
    void theConfigScreenBuildsWithAnUnnamedColorRule() throws Exception {
        addRule("", "minecraft:stick");

        SLibTesting.assertScreenBuilds(SlotAccentsConfigScreen.builder(null, config), englishTexts());
    }

    @Test
    void everyColorRuleHasAButtonWithItsNameAndColorAfterTheOneThatAddsRules() {
        addRule("Artifacts", "prominent:azhar", "prominent:fyralath");
        addRule("Sticks", "minecraft:stick");

        List<Component> buttons = colorRuleButtons();

        assertEquals(3, buttons.size());
        assertEquals(Component.translatable("slot_accents.color_rule.option.new"), buttons.get(0));
        assertEquals(Component.literal("Artifacts").withStyle(style -> style.withColor(ORANGE)), buttons.get(1));
        assertEquals(Component.literal("Sticks").withStyle(style -> style.withColor(ORANGE)), buttons.get(2));
    }

    private void addRule(String name, String... targets) {
        config.modify(changed -> changed.borders.colorRules.add(new ColorRule(name, List.of(targets), ORANGE)));
    }

    private List<Component> colorRuleButtons() {
        ConfigCategory lastTab = SlotAccentsConfigScreen.builder(null, config).buildLib().categories().get(2);
        return lastTab.groups().stream()
                .flatMap(group -> group.options().stream())
                .filter(ButtonOption.class::isInstance)
                .map(option -> option.name())
                .toList();
    }

    private static Path englishTexts() throws Exception {
        return Path.of(SlotAccentsConfigScreenTest.class.getResource("/assets/slot_accents/lang/en_us.json").toURI());
    }
}
