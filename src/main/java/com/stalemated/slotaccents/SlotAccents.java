package com.stalemated.slotaccents;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if forge {
/*import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
*///?} elif neoforge {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
*///?}

//? if forge || neoforge {
/*@Mod(SlotAccents.MOD_ID)
*///?}
public final class SlotAccents {
    public static final String MOD_ID = "slot_accents";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if forge {
    /*public SlotAccents() {
        if (FMLEnvironment.dist == Dist.CLIENT) SlotAccentsClient.init();
    }
    *///?} elif neoforge {
    /*public SlotAccents(Dist dist) {
        if (dist == Dist.CLIENT) SlotAccentsClient.init();
    }
    *///?} else {
    private SlotAccents() {
    }
    //?}
}
