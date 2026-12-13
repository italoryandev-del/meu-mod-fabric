package com.livromod.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record RegrasPayload(String regra) implements CustomPayload {
    public static final CustomPayload.Id<RegrasPayload> ID = new CustomPayload.Id<>(Identifier.of("livromod", "regras"));
    
    public static final PacketCodec<RegistryByteBuf, RegrasPayload> CODEC = 
        PacketCodec.tuple(PacketCodecs.STRING, RegrasPayload::regra, RegrasPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
