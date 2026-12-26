package com.stalemated.slotaccents.mixin;

import com.stalemated.slotaccents.client.SlotAccentPainter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
    @Inject(method = "renderSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;III)V"))
    private void slot_accents$drawUnderItem(GuiGraphics graphics, Slot slot, CallbackInfo ci) {
        SlotAccentPainter.drawUnderItem(graphics, slot.getItem(), slot.x, slot.y);
    }
}
