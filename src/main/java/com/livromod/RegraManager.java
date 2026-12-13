package com.livromod;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Random;

public class RegraManager {
    private static int timer = 0;
    private static final int INTERVALO_TICKS = 30 * 20; // 30 segundos

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            timer++;
            if (timer >= INTERVALO_TICKS) {
                timer = 0;
                sortearJogador(server);
            }
        });
    }

    private static void sortearJogador(MinecraftServer server) {
        var jogadores = server.getPlayerManager().getPlayerList();
        if (jogadores.isEmpty()) return;
        
        ServerPlayerEntity jogador = jogadores.get(new Random().nextInt(jogadores.size()));
        System.out.println("Jogador sorteado para a regra: " + jogador.getName().getString());
        // Aqui chamaremos o pacote para abrir o livro e fazer o efeito visual no futuro
    }
}
