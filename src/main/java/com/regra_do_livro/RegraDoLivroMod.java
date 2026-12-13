package com.regra_do_livro;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiLayersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(RegraDoLivroMod.MOD_ID)
public class RegraDoLivroMod {
    public static final String MOD_ID = "regra_do_livro";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final Item REGRA_LIVRO = registerItem("regra_livro",
            new RegraLivroItem(new Item.Properties().stacksTo(1).fireResistant()));

    public RegraDoLivroMod() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Regra do Livro - Common Setup");
    }

    private void clientSetup(FMLClientSetupEvent event) {
        LOGGER.info("Regra do Livro - Client Setup");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(REGRA_LIVRO);
        }
    }

    @SubscribeEvent
    public void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getItemStack().getItem() == REGRA_LIVRO && event.getEntity() instanceof Player player) {
            if (!player.level().isClientSide()) {
                event.setCancellationResult(InteractionResult.SUCCESS);
                event.setCanceled(true);
                Minecraft.getInstance().execute(() -> {
                    Screen screen = new RegraLivroScreen(player);
                    Minecraft.getInstance().setScreen(screen);
                });
            }
        }
    }

    private static Item registerItem(String name, Item item) {
        ResourceLocation id = ResourceLocation.parse(MOD_ID + ":" + name);
        return BuiltInRegistries.ITEM.register(id, item);
    }
}