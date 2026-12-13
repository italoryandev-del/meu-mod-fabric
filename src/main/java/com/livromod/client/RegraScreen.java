package com.livromod.client;

import com.livromod.network.RegrasPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class RegraScreen extends Screen {
    public RegraScreen() { super(Text.literal("Definir Nova Regra")); }

    @Override
    protected void init() {
        TextFieldWidget input = new TextFieldWidget(textRenderer, width/2-100, height/2-20, 200, 20, Text.literal("Digite a regra"));
        addDrawableChild(input);
        addDrawableChild(ButtonWidget.builder(Text.literal("Confirmar"), b -> {
            ClientPlayNetworking.send(new RegrasPayload(input.getText()));
            this.close();
        }).dimensions(width/2-50, height/2+10, 100, 20).build());
    }
}
