package com.shaurya.elytratoggle;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.client.ClientRegistry;
import org.lwjgl.glfw.GLFW;

public class Keybinds {
    public static final KeyMapping TOGGLE_ELYTRA = new KeyMapping(
            "key.elytratoggle.toggle",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_V,
            "key.categories.movement"
    );

    public static void register() {
        ClientRegistry.registerKeyBinding(TOGGLE_ELYTRA);
    }
}
