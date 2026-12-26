package com.stalemated.slotaccents.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.stalemated.slotaccents.client.InventoryWatcher;
import com.stalemated.slotaccents.client.SlotAccentPainter;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
    @Shadow
    @Nullable
    protected Slot hoveredSlot;

    @Inject(method = "renderSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;III)V"))
    private void slot_accents$drawUnderItem(GuiGraphics graphics, Slot slot, CallbackInfo ci) {
        SlotAccentPainter.drawUnderItem(graphics, slot.getItem(), slot.x, slot.y);
    }

    @WrapOperation(method = "renderSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"))
    private void slot_accents$decorateItem(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, String count, Operation<Void> original, @Local(argsOnly = true) Slot slot) {
        SlotAccentPainter.decorateItem(slot.getItem(), () -> original.call(graphics, font, stack, x, y, count));
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void slot_accents$clearHoveredMark(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        InventoryWatcher.clearHovered(hoveredSlot);
    }
}
