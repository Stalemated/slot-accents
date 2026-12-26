package com.stalemated.slotaccents.border;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ColorRulesTest {
    private static final int ORANGE = 0xE8664F;
    private static final int GOLD = 0xFFAA00;

    private final Map<String, ColorRule> rulesByName = new LinkedHashMap<>();
    private final List<String> warnings = new ArrayList<>();

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void oneMatchingTargetIsEnough() {
        addRule("Artifacts", ORANGE, "minecraft:stick", "rarity:epic");

        assertEquals(OptionalInt.of(ORANGE), colorOf(Items.STICK));
        assertEquals(OptionalInt.of(ORANGE), colorOf(Items.DRAGON_EGG));
    }

    @Test
    void anItemOutsideEveryRuleHasNoColor() {
        addRule("Artifacts", ORANGE, "minecraft:stick");

        assertEquals(OptionalInt.empty(), colorOf(Items.DIRT));
    }

    @Test
    void theFirstMatchingRuleWins() {
        addRule("Sticks", ORANGE, "minecraft:stick");
        addRule("Everything", GOLD, "*");

        assertEquals(OptionalInt.of(ORANGE), colorOf(Items.STICK));
        assertEquals(OptionalInt.of(GOLD), colorOf(Items.DIRT));
    }

    @Test
    void anInvalidTargetIsReportedAndTheOthersStillCount() {
        addRule("Artifacts", ORANGE, "rarity:shiny", "minecraft:stick");

        assertEquals(OptionalInt.of(ORANGE), colorOf(Items.STICK));
        assertEquals(1, warnings.size());
        assertTrue(warnings.get(0).contains("'Artifacts'") && warnings.get(0).contains("'rarity:shiny'"), warnings.get(0));
    }

    private void addRule(String name, int color, String... targets) {
        rulesByName.put(name, new ColorRule(List.of(targets), TextColor.fromRgb(color)));
    }

    private OptionalInt colorOf(Item item) {
        warnings.clear();
        return ColorRules.compile(rulesByName, warnings::add).colorOf(new ItemStack(item));
    }
}
