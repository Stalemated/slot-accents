package com.stalemated.slotaccents;

import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if fabric {
import net.fabricmc.api.ModInitializer;
//?} elif forge {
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
public final class SlotAccents //? if fabric
implements ModInitializer
{
    public static final String MOD_ID = "slot_accents";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if fabric {
    @Override
    public void onInitialize() {
        init();
    }
    //?} elif forge {
    /*public SlotAccents() {
        init();
        if (FMLEnvironment.dist == Dist.CLIENT) SlotAccentsClient.init();
    }
    *///?} elif neoforge {
    /*public SlotAccents(Dist dist) {
        init();
        if (dist == Dist.CLIENT) SlotAccentsClient.init();
    }
    *///?}

    private static void init() {
        SlotAccentsConfigRegistry.register();
    }
}
