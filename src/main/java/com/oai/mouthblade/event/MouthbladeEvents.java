package com.oai.mouthblade.event;

import com.oai.mouthblade.MouthbladeMod;
import com.oai.mouthblade.item.MouthbladeItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MouthbladeMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MouthbladeEvents {
    private static final String TICKS = "mouthblade_idle_ticks";

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player) || player.level().isClientSide) return;
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof MouthbladeItem)) return;
        int kills = MouthbladeItem.getKills(stack) + 1;
        stack.getOrCreateTag().putInt("MouthbladeKills", kills);
        MouthbladeItem.grantBondXp(stack, player, 18);
        if (kills % 5 == 0) {
            player.displayClientMessage(Component.literal("「万象」：第 " + kills + " 个了！我开始怀疑你是不是在刷 KPI。")
                    .withStyle(ChatFormatting.LIGHT_PURPLE), false);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
        Player player = event.player;
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof MouthbladeItem)) return;
        int ticks = player.getPersistentData().getInt(TICKS) + 1;
        player.getPersistentData().putInt(TICKS, ticks);
        if (ticks >= 900) {
            player.getPersistentData().putInt(TICKS, 0);
            if (player.getRandom().nextInt(5) == 0) {
                String[] lines = {
                        "你已经盯着这个方块看了半天。它不会自己变成钻石的。",
                        "我刚做了个梦，梦见自己是一把勺子。比现在有前途。",
                        "你要不要休息一下？我不是关心你，我只是怕你手滑把我扔了。",
                        "前面有怪。别紧张，我也没准备好。",
                        "你背包里那堆泥土……是有收藏癖吗？"
                };
                player.displayClientMessage(Component.literal("「万象」：" + lines[player.getRandom().nextInt(lines.length)])
                        .withStyle(ChatFormatting.LIGHT_PURPLE), false);
            }
        }
    }
}