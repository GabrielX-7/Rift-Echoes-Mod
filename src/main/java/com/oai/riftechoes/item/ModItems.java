package com.oai.riftechoes.item;

import com.oai.riftechoes.RiftEchoes;
import com.oai.riftechoes.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, RiftEchoes.MODID);

    public static final RegistryObject<Item> RIFT_MANUAL = ITEMS.register("rift_manual",
            () -> new RiftManualItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> RIFT_SHARD = ITEMS.register("rift_shard",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> VOID_HEART = ITEMS.register("void_heart",
            () -> new Item(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> RIFT_SIGIL = ITEMS.register("rift_sigil",
            () -> new RiftSigilItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> RIFT_BLADE = ITEMS.register("rift_blade",
            () -> new RiftBladeItem(new RiftTier(), 5, -2.4F, new Item.Properties().durability(1800)));

    public static final RegistryObject<Item> RIFT_STALKER_SPAWN_EGG = ITEMS.register("rift_stalker_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RIFT_STALKER, 0x241535, 0xB64CFF, new Item.Properties()));

    private ModItems() {}
}
