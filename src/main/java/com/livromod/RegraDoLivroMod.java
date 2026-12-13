package com.livromod;

import com.livromod.network.OpenGuiPayload;
import com.livromod.network.RegrasPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.core.particles.ParticleTypes;
import java.util.Random;

public class RegraDoLivroMod implements ModInitializer {
    public static final String MOD_ID = "regradolivro";

    private int timer = 0;
    private final int INTERVALO = 6000;

    public static final ResourceKey<Item> LIVRO_KEY = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "livro_magico"));
    public static Item LIVRO_MAGICO;

    @Override
    public void onInitialize() {
        // Registra o item durante a inicialização do mod
        LIVRO_MAGICO = Registry.register(
            Registry.ITEM,
            LIVRO_KEY.location(),
            new Item(new Item.Properties())
        );

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS).register(content -> content.accept(LIVRO_MAGICO));

        PayloadTypeRegistry.playS2C().register(OpenGuiPayload.ID, OpenGuiPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(RegrasPayload.ID, RegrasPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(RegrasPayload.ID, (payload, context) -> {
            System.out.println("Nova regra recebida: " + payload.regra());
        });

        ServerTickEvents.START_SERVER_TICK.register(server -> {
            if (timer++ >= INTERVALO) {
                timer = 0;
                var players = server.getPlayerList().getPlayers();
                if (!players.isEmpty()) {
                    ServerPlayer p = players.get(new Random().nextInt(players.size()));
                    ServerLevel level = p.serverLevel();
                    level.sendParticles(ParticleTypes.FIREWORK, p.getX(), p.getY()+2, p.getZ(), 20, 0.5, 1, 0.5, 0.1);
                    ServerPlayNetworking.send(p, new OpenGuiPayload());
                }
            }
        });
    }
}