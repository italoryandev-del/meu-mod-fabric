package com.livromod.gui;

import com.livromod.network.RegrasPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class RegraScreen extends Screen {
    private TextFieldWidget inputField;

    public RegraScreen() {
        super(Text.literal("Configurar Regra"));
    }

    @Override
    protected void init() {
        this.inputField = new TextFieldWidget(this.textRenderer, this.width / 2 - 100, this.height / 2 - 20, 200, 20, Text.literal("Digite a regra..."));
        this.addDrawableChild(inputField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Enviar"), button -> {
            ClientPlayNetworking.send(new RegrasPayload(inputField.getText()));
            this.close();
        }).dimensions(this.width / 2 - 50, this.height / 2 + 10, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
    }
}
