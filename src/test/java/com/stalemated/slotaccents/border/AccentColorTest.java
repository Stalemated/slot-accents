package com.stalemated.slotaccents.border;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.junit.jupiter.api.Test;

import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AccentColorTest {
    private static final Style COMMON = Style.EMPTY.withColor(ChatFormatting.WHITE);
    private static final Style RARE = Style.EMPTY.withColor(ChatFormatting.AQUA);
    private static final OptionalInt NO_BORDER = OptionalInt.empty();
    private static final OptionalInt WHITE = OptionalInt.of(0xFFFFFF);
    private static final OptionalInt RED = OptionalInt.of(0xFF5555);
    private static final OptionalInt ORANGE = OptionalInt.of(0xD1611F);
    private static final OptionalInt GREEN = OptionalInt.of(0x55FF55);
    private static final OptionalInt AQUA = OptionalInt.of(0x55FFFF);

    @Test
    void aPlainNameTakesTheRarityColor() {
        assertEquals(AQUA, colorOf(Component.literal("Golden Apple"), RARE, ColorSource.NAME));
    }

    @Test
    void aRenamedRareItemFollowsItsName() {
        Component name = Component.literal("Golden Apple").withStyle(ChatFormatting.RED);

        assertEquals(RED, colorOf(name, RARE, ColorSource.NAME));
    }

    @Test
    void aNameWithSeveralColorsUsesTheFirst() {
        Component name = Component.empty()
                .append(Component.literal("Red ").withStyle(ChatFormatting.RED))
                .append(Component.literal("Blue").withStyle(ChatFormatting.BLUE));

        assertEquals(RED, colorOf(name, COMMON, ColorSource.NAME));
    }

    @Test
    void theColorOfAChildTextCounts() {
        Component name = Component.literal("").append(Component.literal("Inner").withStyle(ChatFormatting.GREEN));

        assertEquals(GREEN, colorOf(name, COMMON, ColorSource.NAME));
    }

    @Test
    void leadingSpacesDoNotDecideTheColor() {
        Component name = Component.literal("  ").append(Component.literal("Stone").withStyle(ChatFormatting.RED));

        assertEquals(RED, colorOf(name, RARE, ColorSource.NAME));
    }

    @Test
    void aWhiteNameHasNoBorder() {
        Component name = Component.literal("Stone").withStyle(ChatFormatting.WHITE);

        assertEquals(NO_BORDER, colorOf(name, RARE, ColorSource.NAME));
    }

    @Test
    void aCommonItemHasNoBorder() {
        assertEquals(NO_BORDER, colorOf(Component.literal("Dirt"), COMMON, ColorSource.NAME));
        assertEquals(NO_BORDER, colorOf(Component.literal("Dirt"), COMMON, ColorSource.RARITY));
    }

    @Test
    void aCommonItemGetsAWhiteBorderWhenCommonItemsAreShown() {
        assertEquals(WHITE, AccentColor.of(Component.literal("Dirt"), false, COMMON, ColorSource.NAME, true));
        assertEquals(WHITE, AccentColor.of(Component.literal("Dirt"), false, COMMON, ColorSource.RARITY, true));
        assertEquals(WHITE, AccentColor.of(Component.literal("Dirt"), false, Style.EMPTY, ColorSource.NAME, true));
    }

    @Test
    void showingCommonItemsKeepsTheOtherColors() {
        assertEquals(AQUA, AccentColor.of(Component.literal("Golden Apple"), false, RARE, ColorSource.NAME, true));
    }

    @Test
    void aNameThatStartsWithAWhiteTierIconHasNoBorder() {
        Component name = Component.literal("§4§r§F\uE000§r")
                .append(" ")
                .append(Component.literal("Iron Axe"))
                .withStyle(ChatFormatting.RED);

        assertEquals(NO_BORDER, colorOf(name, COMMON, ColorSource.NAME));
    }

    @Test
    void theAlphaOfANameColorIsIgnored() {
        assertEquals(ORANGE, colorOf(nameColored(0xFFD1611F), COMMON, ColorSource.NAME));
    }

    @Test
    void aWhiteNameWithAlphaHasNoBorder() {
        assertEquals(NO_BORDER, colorOf(nameColored(0xFFFFFFFF), RARE, ColorSource.NAME));
    }

    @Test
    void aWhiteNameWithAlphaGetsAWhiteBorderWhenCommonItemsAreShown() {
        assertEquals(WHITE, AccentColor.of(nameColored(0xFFFFFFFF), false, COMMON, ColorSource.NAME, true));
    }

    @Test
    void theRaritySourceIgnoresTheName() {
        Component name = Component.literal("Golden Apple").withStyle(ChatFormatting.RED);

        assertEquals(AQUA, colorOf(name, RARE, ColorSource.RARITY));
    }

    @Test
    void aTieredItemTakesTheColorOfItsTier() {
        assertEquals(RED, tierColorOf(tieredName(ChatFormatting.RED), COMMON, ColorSource.NAME));
    }

    @Test
    void theTierColorComesBeforeTheRarity() {
        assertEquals(RED, tierColorOf(tieredName(ChatFormatting.RED), RARE, ColorSource.RARITY));
    }

    @Test
    void aWhiteTierHasNoBorder() {
        assertEquals(NO_BORDER, tierColorOf(tieredName(ChatFormatting.WHITE), RARE, ColorSource.RARITY));
    }

    @Test
    void aTierWithoutColorLeavesTheNameColor() {
        assertEquals(AQUA, tierColorOf(Component.literal("Iron Axe"), RARE, ColorSource.NAME));
    }

    @Test
    void theAlphaOfATierColorIsIgnored() {
        assertEquals(ORANGE, tierColorOf(nameColored(0xFFD1611F), RARE, ColorSource.RARITY));
    }

    private static Component nameColored(int color) {
        return Component.literal("Azhar").withStyle(style -> style.withColor(color));
    }

    private static Component tieredName(ChatFormatting tier) {
        return Component.literal("§F\uE000§r").append(" ").append(Component.literal("Iron Axe")).withStyle(tier);
    }

    private static OptionalInt tierColorOf(Component hoverName, Style rarityStyle, ColorSource source) {
        return AccentColor.of(hoverName, true, rarityStyle, source, false);
    }

    private static OptionalInt colorOf(Component hoverName, Style rarityStyle, ColorSource source) {
        return AccentColor.of(hoverName, false, rarityStyle, source, false);
    }
}
