package com.stalemated.slotaccents.border;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TierifyTierTest {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theTierColorsTheNameOfATieredItem() {
        assertTrue(TierifyTier.colorsNameOf(tieredAxe()));
    }

    @Test
    void aRenamedTieredItemKeepsItsOwnName() {
        assertFalse(TierifyTier.colorsNameOf(tieredAxe().setHoverName(Component.literal("Old Faithful"))));
    }

    @Test
    void anItemWithoutTierIsNotTiered() {
        assertFalse(TierifyTier.colorsNameOf(new ItemStack(Items.IRON_AXE)));
    }

    private static ItemStack tieredAxe() {
        ItemStack axe = new ItemStack(Items.IRON_AXE);
        axe.getOrCreateTagElement("Tiered").putString("Tier", "tiered:mythic_axe");
        return axe;
    }
}
