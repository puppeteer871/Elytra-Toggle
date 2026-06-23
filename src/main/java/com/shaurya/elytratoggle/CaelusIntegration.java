package com.shaurya.elytratoggle;

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.caelus.api.CaelusApi;

import java.util.UUID;

public class CaelusIntegration {
    private static final UUID CAELUS_MODIFIER_UUID = UUID.fromString("1e4a3b2c-6f8d-4e9b-a3d1-5c7e8f9a0b1c");

    public static void updateAttribute(Player player, boolean enabled) {
        try {
            AttributeInstance attribute = player.getAttribute(CaelusApi.getInstance().getFlightAttribute());
            if (attribute != null) {
                attribute.removeModifier(CAELUS_MODIFIER_UUID);
                if (!enabled) {
                    attribute.addTransientModifier(new AttributeModifier(CAELUS_MODIFIER_UUID, "Elytra Toggle Disable", -1000.0, AttributeModifier.Operation.ADDITION));
                }
            }
        } catch (Throwable e) {
            // Ignore if Caelus fails or API changes
        }
    }
}
