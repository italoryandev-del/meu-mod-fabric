package com.example.fabrictutorial.client;

import com.example.fabrictutorial.FabricTutorial;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class KeyBindingRegistry implements ClientModInitializer {
    public static KeyBinding tutorialKey;

    @Override
    public void onInitializeClient() {
        tutorialKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.fabrictutorial.tutorial",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_T,
            "category.fabrictutorial.general"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (tutorialKey.wasPressed()) {
                if (client.player != null) {
                    client.player.sendMessage(net.minecraft.text.Text.literal("§bTecla T pressionada!"), false);
                }
            }
        });

        FabricTutorial.LOGGER.info("Key bindings registrados!");
    }
}