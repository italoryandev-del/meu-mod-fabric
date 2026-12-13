package com.livromod;

import com.livromod.network.OpenGuiPayload;
import com.livromod.network.RegrasPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.Random;

public class RegraDoLivroMod implements ModInitializer {
    public static final String MOD_ID = "regradolivro";

    private int timer = 0;
    private final int INTERVALO = 6000;

    public static final RegistryKey<Item> LIVRO_KEY = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "livro_magico"));
    public static Item LIVRO_MAGICO;

    @Override
    public void onInitialize() {
        // Registra o item durante a inicialização do mod (não em tempo estático)
        LIVRO_MAGICO = Registry.register(
            Registries.ITEM,
            LIVRO_KEY,
            new Item(new Item.Settings())
        );

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(content -> content.add(LIVRO_MAGICO));

        PayloadTypeRegistry.playS2C().register(OpenGuiPayload.ID, OpenGuiPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(RegrasPayload.ID, RegrasPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(RegrasPayload.ID, (payload, context) -> {
            System.out.println("Nova regra recebida: " + payload.regra());
        });

        ServerTickEvents.START_SERVER_TICK.register(server -> {
            if (timer++ >= INTERVALO) {
                timer = 0;
                var players = server.getPlayerManager().getPlayerList();
                if (!players.isEmpty()) {
                    ServerPlayerEntity p = players.get(new Random().nextInt(players.size()));
                    p.getServerWorld().spawnParticles(ParticleTypes.FIREWORK, p.getX(), p.getY()+2, p.getZ(), 20, 0.5, 1, 0.5, 0.1);
                    ServerPlayNetworking.send(p, new OpenGuiPayload());
                }
            }
        });
    }
}
