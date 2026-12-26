package com.stalemated.slotaccents.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.stalemated.slotaccents.client.SlotAccentPainter;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Inject(method = "renderSlot", at = @At("HEAD"))
    private void slot_accents$drawUnderHotbarItem(GuiGraphics graphics, int x, int y, float partialTick, Player player, ItemStack stack, int seed, CallbackInfo ci) {
        SlotAccentPainter.drawUnderHotbarItem(graphics, stack, x, y);
    }

    @WrapOperation(method = "renderSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V"))
    private void slot_accents$decorateHotbarItem(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, Operation<Void> original) {
        SlotAccentPainter.decorateHotbarItem(stack, () -> original.call(graphics, font, stack, x, y));
    }
}
