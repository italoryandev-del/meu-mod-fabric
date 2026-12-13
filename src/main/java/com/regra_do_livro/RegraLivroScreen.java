package com.regra_do_livro;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;

public class RegraLivroScreen extends Screen {
    private static final ResourceLocation BOOK_TEXTURE = ResourceLocation.parse("regra_do_livro:textures/gui/regra_livro.png");
    private static final int BOOK_WIDTH = 192;
    private static final int BOOK_HEIGHT = 192;
    private static final int TEXT_X = 20;
    private static final int TEXT_Y = 20;
    private static final int TEXT_WIDTH = 150;
    private static final int TEXT_HEIGHT = 130;

    private final Player player;
    private EditBox titleField;
    private EditBox contentField;
    private Button saveButton;
    private Button closeButton;
    private int guiLeft;
    private int guiTop;

    public RegraLivroScreen(Player player) {
        super(Component.translatable("gui.regra_do_livro.regra_livro.title"));
        this.player = player;
    }

    @Override
    protected void init() {
        this.guiLeft = (this.width - BOOK_WIDTH) / 2;
        this.guiTop = (this.height - BOOK_HEIGHT) / 2;

        this.titleField = new EditBox(this.font, this.guiLeft + TEXT_X, this.guiTop + TEXT_Y, TEXT_WIDTH, 20, Component.translatable("gui.regra_do_livro.regra_livro.title_field"));
        this.titleField.setMaxLength(32);
        this.titleField.setResponder(s -> {});
        this.addRenderableWidget(this.titleField);

        this.contentField = new EditBox(this.font, this.guiLeft + TEXT_X, this.guiTop + TEXT_Y + 30, TEXT_WIDTH, TEXT_HEIGHT - 30, Component.translatable("gui.regra_do_livro.regra_livro.content_field"));
        this.contentField.setMaxLength(500);
        this.contentField.setResponder(s -> {});
        this.addRenderableWidget(this.contentField);

        this.saveButton = Button.builder(Component.translatable("gui.regra_do_livro.regra_livro.save"), btn -> saveBook())
                .bounds(this.guiLeft + TEXT_X, this.guiTop + TEXT_Y + TEXT_HEIGHT + 10, 70, 20)
                .build();
        this.addRenderableWidget(this.saveButton);

        this.closeButton = Button.builder(Component.translatable("gui.regra_do_livro.regra_livro.close"), btn -> onClose())
                .bounds(this.guiLeft + TEXT_X + 80, this.guiTop + TEXT_Y + TEXT_HEIGHT + 10, 70, 20)
                .build();
        this.addRenderableWidget(this.closeButton);

        super.init();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        
        guiGraphics.blit(BOOK_TEXTURE, this.guiLeft, this.guiTop, 0, 0, BOOK_WIDTH, BOOK_HEIGHT);
        
        guiGraphics.drawString(this.font, this.title, this.guiLeft + TEXT_X, this.guiTop + 5, 0x404040, false);
        
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void saveBook() {
        String title = this.titleField.getValue().trim();
        String content = this.contentField.getValue().trim();
        
        if (title.isEmpty() || content.isEmpty()) {
            return;
        }
        
        if (this.player.level().isClientSide()) {
            this.player.sendSystemMessage(Component.literal("Livro salvo: " + title));
        }
        
        this.onClose();
    }
}