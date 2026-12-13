package com.example.fabrictutorial.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import java.util.List;

public class CustomItem extends Item {
    public CustomItem(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipType context) {
        tooltip.add(Text.literal("§7Um item personalizado do tutorial!").formatted(Formatting.GRAY));
        tooltip.add(Text.literal("§eClique direito para uma surpresa...").formatted(Formatting.YELLOW));
        super.appendTooltip(stack, world, tooltip, context);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, net.minecraft.entity.LivingEntity user) {
        if (!world.isClient) {
            user.sendMessage(Text.literal("§aVocê usou o item tutorial!"), true);
        }
        return super.finishUsing(stack, world, user);
    }
}