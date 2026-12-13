package com.regra_do_livro;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;

public class RegraDoLivroMod implements ModInitializer, ClientModInitializer {
    public static final String MOD_ID = "regra_do_livro";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final Item REGRA_LIVRO = new RegraLivroItem(new Item.Properties().stacksTo(1).fireResistant());

    // Key binding para abrir o livro
    private static KeyMapping openBookKey;

    @Override
    public void onInitialize() {
        // Registrar item
        net.minecraft.core.registries.BuiltInRegistries.register(Registries.ITEM, ResourceLocation.parse(MOD_ID + ":regra_livro"), REGRA_LIVRO);
        
        // Adicionar à aba criativa
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.add(REGRA_LIVRO);
        });

        LOGGER.info("Regra do Livro - Initialized");
    }

    @Override
    public void onInitializeClient() {
        // Registrar key binding
        openBookKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.regra_do_livro.open_book",
            GLFW.GLFW_KEY_B,
            "key.categories.regra_do_livro"
        ));

        // Verificar key press no client tick
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openBookKey != null && openBookKey.consumeClick()) {
                Player player = client.player;
                if (player != null && player.getMainHandItem().getItem() == REGRA_LIVRO) {
                    client.setScreen(new RegraLivroScreen(player));
                }
            }
        });

        LOGGER.info("Regra do Livro - Client Initialized");
    }
}