package com.shaurya.elytratoggle;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.chat.TextComponent;

import java.util.function.Supplier;

public class ToggleElytraPacket {
    public ToggleElytraPacket() {
    }

    public ToggleElytraPacket(FriendlyByteBuf buf) {
    }

    public void toBytes(FriendlyByteBuf buf) {
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.getCapability(ElytraToggleProvider.ELYTRA_TOGGLE).ifPresent(cap -> {
                    boolean newState = !cap.isEnabled();
                    cap.setEnabled(newState);
                    
                    if (ElytraToggleMod.isCaelusLoaded) {
                        CaelusIntegration.updateAttribute(player, newState);
                    }
                    
                    player.displayClientMessage(new TextComponent("Elytra flight " + (newState ? "ENABLED" : "DISABLED")), true);
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
