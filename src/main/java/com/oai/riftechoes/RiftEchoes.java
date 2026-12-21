package com.oai.riftechoes;

import com.oai.riftechoes.entity.ModEntities;
import com.oai.riftechoes.item.ModCreativeTabs;
import com.oai.riftechoes.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(RiftEchoes.MODID)
public class RiftEchoes {
    public static final String MODID = "rift_echoes";

    public RiftEchoes() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITY_TYPES.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        modBus.addListener(ModEntities::registerAttributes);
    }
}
