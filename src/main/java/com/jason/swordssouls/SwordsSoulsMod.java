package com.jason.swordssouls;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
@Mod(SwordsSoulsMod.ID)
public class SwordsSoulsMod {
    public static final String ID = "swordssouls";
    public static final DeferredRegister<Item> ITENS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);
    public static final RegistryObject<Item> LONG_DIAMOND_SWORD = ITENS.register("long_diamond_sword", LongDiamondSword::new);
    public SwordsSoulsMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITENS.register(bus);
        bus.addListener(this::abaCriativo);
        Rede.registrar();
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(Eventos.class);
    }
    private void abaCriativo(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.COMBAT) e.accept(LONG_DIAMOND_SWORD);
    }
}
