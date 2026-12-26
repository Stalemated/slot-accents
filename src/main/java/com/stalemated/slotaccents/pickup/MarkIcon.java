package com.stalemated.slotaccents.pickup;

import com.stalemated.lib.config.annotation.SharedEnumNames;
import com.stalemated.slotaccents.SlotAccents;
import net.minecraft.resources.ResourceLocation;

import java.util.Locale;

@SharedEnumNames("slot_accents.mark_icon")
public enum MarkIcon {
    DOT,
    GEM,
    EXCLAMATION,
    STAR;

    public static final int SIZE = 7;

    private final ResourceLocation texture = new ResourceLocation(SlotAccents.MOD_ID, "textures/gui/new_item/" + name().toLowerCase(Locale.ROOT) + ".png");

    public ResourceLocation texture() {
        return texture;
    }
}
