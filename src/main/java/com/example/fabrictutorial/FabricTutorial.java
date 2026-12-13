package com.example.fabrictutorial;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FabricTutorial implements ModInitializer {
    public static final String MOD_ID = "fabrictutorial";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Inicializando Fabric Tutorial Mod!");

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                net.minecraft.command.CommandManager.literal("tutorial")
                    .executes(context -> {
                        context.getSource().sendFeedback(() -> Text.literal("§aFabric Tutorial Mod funcionando!"), false);
                        return 1;
                    })
            );
        });
    }
}