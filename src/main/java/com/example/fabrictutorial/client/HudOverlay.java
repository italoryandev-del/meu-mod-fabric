package com.example.fabrictutorial.client;

import com.example.fabrictutorial.FabricTutorial;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class HudOverlay {
    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;

            String msg = "§eFabric Tutorial Mod §7| §fCoords: "
                + (int)client.player.getX() + ", "
                + (int)client.player.getY() + ", "
                + (int)client.player.getZ();

            drawContext.drawTextWithShadow(
                client.textRenderer,
                Text.literal(msg),
                5, 5,
                0xFFFFFF
            );
        });

        FabricTutorial.LOGGER.info("HUD overlay registrado!");
    }
}