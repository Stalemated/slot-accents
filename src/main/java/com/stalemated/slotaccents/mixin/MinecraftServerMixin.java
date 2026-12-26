package com.stalemated.slotaccents.mixin;

import com.stalemated.slotaccents.SlotAccents;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @Inject(method = "loadLevel", at = @At("HEAD"))
    private void slot_accents$logLevelLoad(CallbackInfo ci) {
        SlotAccents.LOGGER.info("{} sees the level loading", SlotAccents.MOD_ID);
    }
}
