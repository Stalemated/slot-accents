package com.stalemated.slotaccents;

import com.stalemated.lib.client.SLibConfigScreens;
import com.stalemated.slotaccents.client.InventoryWatcher;
import com.stalemated.slotaccents.client.SlotColors;
import com.stalemated.slotaccents.config.SlotAccentsConfigRegistry;
import com.stalemated.slotaccents.config.SlotAccentsConfigScreen;

//? if fabric {
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//?}

public final class SlotAccentsClient //? if fabric
implements ClientModInitializer
{
    //? if fabric {
    @Override
    public void onInitializeClient() {
        init();
        ClientTickEvents.END_CLIENT_TICK.register(minecraft -> SlotColors.forget());
        ClientTickEvents.END_CLIENT_TICK.register(InventoryWatcher::tick);
    }
    //?} else {
    /*private SlotAccentsClient() {
    }
    *///?}

    static void init() {
        SlotAccentsConfigRegistry.register();
        SLibConfigScreens.register(SlotAccents.MOD_ID, () -> SlotAccentsConfigScreen::create);
    }
}
