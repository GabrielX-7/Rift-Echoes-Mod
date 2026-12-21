package com.oai.riftechoes.item;

import com.oai.riftechoes.RiftEchoes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RiftEchoes.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.rift_echoes.main"))
                    .icon(() -> new ItemStack(ModItems.RIFT_SIGIL.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RIFT_MANUAL.get());
                        output.accept(ModItems.RIFT_SIGIL.get());
                        output.accept(ModItems.RIFT_SHARD.get());
                        output.accept(ModItems.VOID_HEART.get());
                        output.accept(ModItems.RIFT_BLADE.get());
                        output.accept(ModItems.RIFT_STALKER_SPAWN_EGG.get());
                    })
                    .build()
    );

    private ModCreativeTabs() {}
}
