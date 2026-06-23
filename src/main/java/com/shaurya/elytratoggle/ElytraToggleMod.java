package com.shaurya.elytratoggle;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("elytratoggle")
public class ElytraToggleMod {
    public static final String MODID = "elytratoggle";
    public static boolean isCaelusLoaded = false;

    public ElytraToggleMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::registerCaps);

        MinecraftForge.EVENT_BUS.register(this);
        isCaelusLoaded = ModList.get().isLoaded("caelus");
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(PacketHandler::register);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        Keybinds.register();
    }

    private void registerCaps(RegisterCapabilitiesEvent event) {
        event.register(IElytraToggle.class);
    }

    @SubscribeEvent
    public void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            if (!event.getObject().getCapability(ElytraToggleProvider.ELYTRA_TOGGLE).isPresent()) {
                event.addCapability(new ResourceLocation(MODID, "elytra_toggle"), new ElytraToggleProvider());
            }
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            while (Keybinds.TOGGLE_ELYTRA.consumeClick()) {
                PacketHandler.INSTANCE.sendToServer(new ToggleElytraPacket());
            }
        }
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.player != null) {
            event.player.getCapability(ElytraToggleProvider.ELYTRA_TOGGLE).ifPresent(cap -> {
                if (!cap.isEnabled()) {
                    // Fallback for vanilla/non-caelus
                    if (event.player.isFallFlying()) {
                        event.player.stopFallFlying();
                    }
                }
            });
        }
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (isCaelusLoaded && event.getPlayer() != null) {
            event.getPlayer().getCapability(ElytraToggleProvider.ELYTRA_TOGGLE).ifPresent(cap -> {
                CaelusIntegration.updateAttribute(event.getPlayer(), cap.isEnabled());
            });
        }
    }

    @SubscribeEvent
    public void onPlayerClone(PlayerEvent.Clone event) {
        event.getOriginal().getCapability(ElytraToggleProvider.ELYTRA_TOGGLE).ifPresent(oldCap -> {
            event.getPlayer().getCapability(ElytraToggleProvider.ELYTRA_TOGGLE).ifPresent(newCap -> {
                newCap.setEnabled(oldCap.isEnabled());
                if (isCaelusLoaded) {
                    CaelusIntegration.updateAttribute(event.getPlayer(), newCap.isEnabled());
                }
            });
        });
    }
}
