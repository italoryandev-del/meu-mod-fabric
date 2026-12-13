package com.livromod.network;

import com.livromod.RegraDoLivroMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record OpenGuiPayload() implements CustomPacketPayload {
    public static final Type<OpenGuiPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(RegraDoLivroMod.MOD_ID, "open_gui"));
    public static final StreamCodec<FriendlyByteBuf, OpenGuiPayload> STREAM_CODEC = StreamCodec.unit(new OpenGuiPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}