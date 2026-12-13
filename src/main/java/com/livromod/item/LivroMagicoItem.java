package com.livromod.item;

import com.livromod.client.RegraScreen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;

public class LivroMagicoItem extends Item {
    public LivroMagicoItem(Properties settings) {
        super(settings);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            abrirGui();
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }

    @Environment(EnvType.CLIENT)
    private void abrirGui() {
        Minecraft.getInstance().setScreen(new RegraScreen());
    }
}