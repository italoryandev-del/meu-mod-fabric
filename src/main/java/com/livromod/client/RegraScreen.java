package com.livromod.client;

import com.livromod.network.RegrasPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class RegraScreen extends Screen {
    private EditBox input;

    public RegraScreen() { super(Component.literal("Definir Nova Regra")); }

    @Override
    protected void init() {
        this.input = new EditBox(this.font, this.width/2-100, this.height/2-20, 200, 20, Component.literal("Digite a regra"));
        this.addWidget(this.input);
        this.addRenderableWidget(Button.builder(Component.literal("Confirmar"), b -> {
            ClientPlayNetworking.send(new RegrasPayload(this.input.getValue()));
            this.onClose();
        }).bounds(this.width/2-50, this.height/2+10, 100, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics);
        guiGraphics.drawCenteredString(this.font, this.title, this.width/2, this.height/2-40, 0xFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }
}