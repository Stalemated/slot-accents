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
    private static final OptionalInt RED = OptionalInt.of(0xFF5555);
    private static final OptionalInt GREEN = OptionalInt.of(0x55FF55);
    private static final OptionalInt AQUA = OptionalInt.of(0x55FFFF);

    @Test
    void aPlainNameTakesTheRarityColor() {
        assertEquals(AQUA, AccentColor.of(Component.literal("Golden Apple"), RARE, ColorSource.NAME));
    }

    @Test
    void aRenamedRareItemFollowsItsName() {
        Component name = Component.literal("Golden Apple").withStyle(ChatFormatting.RED);

        assertEquals(RED, AccentColor.of(name, RARE, ColorSource.NAME));
    }

    @Test
    void aNameWithSeveralColorsUsesTheFirst() {
        Component name = Component.empty()
                .append(Component.literal("Red ").withStyle(ChatFormatting.RED))
                .append(Component.literal("Blue").withStyle(ChatFormatting.BLUE));

        assertEquals(RED, AccentColor.of(name, COMMON, ColorSource.NAME));
    }

    @Test
    void theColorOfAChildTextCounts() {
        Component name = Component.literal("").append(Component.literal("Inner").withStyle(ChatFormatting.GREEN));

        assertEquals(GREEN, AccentColor.of(name, COMMON, ColorSource.NAME));
    }

    @Test
    void leadingSpacesDoNotDecideTheColor() {
        Component name = Component.literal("  ").append(Component.literal("Stone").withStyle(ChatFormatting.RED));

        assertEquals(RED, AccentColor.of(name, RARE, ColorSource.NAME));
    }

    @Test
    void aWhiteNameHasNoBorder() {
        Component name = Component.literal("Stone").withStyle(ChatFormatting.WHITE);

        assertEquals(NO_BORDER, AccentColor.of(name, RARE, ColorSource.NAME));
    }

    @Test
    void aCommonItemHasNoBorder() {
        assertEquals(NO_BORDER, AccentColor.of(Component.literal("Dirt"), COMMON, ColorSource.NAME));
        assertEquals(NO_BORDER, AccentColor.of(Component.literal("Dirt"), COMMON, ColorSource.RARITY));
    }

    @Test
    void aNameThatStartsWithAWhiteTierIconHasNoBorder() {
        Component name = Component.literal("§4§r§F\uE000§r")
                .append(" ")
                .append(Component.literal("Iron Axe"))
                .withStyle(ChatFormatting.RED);

        assertEquals(NO_BORDER, AccentColor.of(name, COMMON, ColorSource.NAME));
    }

    @Test
    void theRaritySourceIgnoresTheName() {
        Component name = Component.literal("Golden Apple").withStyle(ChatFormatting.RED);

        assertEquals(AQUA, AccentColor.of(name, RARE, ColorSource.RARITY));
    }
}
