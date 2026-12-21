package com.oai.riftechoes.entity;

import com.oai.riftechoes.RiftEchoes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, RiftEchoes.MODID);

    public static final RegistryObject<EntityType<RiftStalker>> RIFT_STALKER = ENTITY_TYPES.register(
            "rift_stalker",
            () -> EntityType.Builder.of(RiftStalker::new, MobCategory.MONSTER)
                    .sized(0.82F, 2.45F)
                    .clientTrackingRange(12)
                    .updateInterval(2)
                    .build("rift_echoes:rift_stalker")
    );

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(RIFT_STALKER.get(), RiftStalker.createAttributes().build());
    }

    private ModEntities() {}
}
