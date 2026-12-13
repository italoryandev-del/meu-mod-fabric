package com.livromod.network;

import com.livromod.RegraDoLivroMod;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record OpenGuiPayload() implements CustomPayload {
    public static final Id<OpenGuiPayload> ID = new Id<>(Identifier.of(RegraDoLivroMod.MOD_ID, "open_gui"));
    public static final PacketCodec<RegistryByteBuf, OpenGuiPayload> CODEC = PacketCodec.unit(new OpenGuiPayload());
    @Override public Id<? extends CustomPayload> getId() { return ID; }
}
