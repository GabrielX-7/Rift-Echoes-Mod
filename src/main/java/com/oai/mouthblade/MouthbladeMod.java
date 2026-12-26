package com.oai.mouthblade;

import com.oai.mouthblade.item.MouthbladeItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(MouthbladeMod.MODID)
public class MouthbladeMod {
    public static final String MODID = "mouthblade";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Item> ECHO_CRYSTAL = ITEMS.register("echo_crystal",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<MouthbladeItem> MOUTHBLADE = ITEMS.register("mouthblade",
            () -> new MouthbladeItem(new Item.Properties().durability(2031)));

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mouthblade.main"))
                    .icon(() -> new ItemStack(MOUTHBLADE.get()))
                    .displayItems((params, output) -> {
                        output.accept(MOUTHBLADE.get());
                        output.accept(ECHO_CRYSTAL.get());
                    }).build());

    public MouthbladeMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        TABS.register(bus);
    }
}