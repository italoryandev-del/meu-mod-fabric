package com.livromod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record RegrasPayload(String regra) implements CustomPacketPayload {
    public static final Type<RegrasPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("regradolivro", "regras"));
    
    public static final StreamCodec<FriendlyByteBuf, RegrasPayload> STREAM_CODEC = 
        StreamCodec.member(String::new, RegrasPayload::regra, RegrasPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}