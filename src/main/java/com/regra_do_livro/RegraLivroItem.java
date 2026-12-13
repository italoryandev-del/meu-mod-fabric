package com.regra_do_livro;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import java.util.List;

public class RegraLivroItem extends Item {
    public RegraLivroItem(Properties props) {
        super(props);
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.regra_do_livro.regra_livro.tooltip"));
        super.appendHoverText(stack, level, tooltip, flag);
    }
}