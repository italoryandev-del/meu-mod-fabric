package com.livromod;

import com.livromod.network.RegrasPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class RegraLivroMod implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(RegrasPayload.ID, RegrasPayload.CODEC);
        
        // Inicializa o gerenciador de regras (timer)
        RegraManager.init();
        
        ServerPlayNetworking.registerGlobalReceiver(RegrasPayload.ID, (payload, context) -> {
            String mensagem = payload.regra();
            // A integração com Gemini será chamada aqui
            System.out.println("Regra recebida pelo Gemini: " + mensagem);
        });
    }
}
