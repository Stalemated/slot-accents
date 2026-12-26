package com.stalemated.slotaccents;

import com.stalemated.lib.client.SLibConfigScreens;
import com.stalemated.slotaccents.config.SlotAccentsConfigScreen;

//? if fabric
import net.fabricmc.api.ClientModInitializer;

public final class SlotAccentsClient //? if fabric
implements ClientModInitializer
{
    //? if fabric {
    @Override
    public void onInitializeClient() {
        init();
    }
    //?} else {
    /*private SlotAccentsClient() {
    }
    *///?}

    static void init() {
        SLibConfigScreens.register(SlotAccents.MOD_ID, () -> SlotAccentsConfigScreen::create);
    }
}
