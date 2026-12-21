package com.oai.riftechoes.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

/** In-game field guide explaining the Rift Echoes progression loop. */
public class RiftManualItem extends Item {
    public RiftManualItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.sendSystemMessage(Component.literal("《裂隙回响·调查手册》")
                    .withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.BOLD));
            player.sendSystemMessage(Component.literal("【第一步：制作召唤符】3×3：哭泣的黑曜石放四角；紫水晶碎片放上下左右；末影之眼放中心。")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
            player.sendSystemMessage(Component.literal("【第二步：召唤猎手】手持裂隙召唤符，对着方块右键。它会消耗一枚召唤符，Boss不会自然消失。")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
            player.sendSystemMessage(Component.literal("【第三步：收集战利品】击败裂隙猎手会掉落3–5枚裂隙碎片，并有30%概率掉落虚空之心。")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
            player.sendSystemMessage(Component.literal("【第四步：锻造裂隙刃】顶部中间放裂隙碎片；中排为碎片、虚空之心、碎片；底部中间放钻石剑。")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
            player.sendSystemMessage(Component.literal("【武器技能】手持裂隙刃右键：向前突进并斩击周围敌人，冷却4秒。裂隙碎片可修复裂隙刃。")
                    .withStyle(ChatFormatting.AQUA));
            player.sendSystemMessage(Component.literal("提示：Boss半血后会进入狂暴阶段，移动更快、技能更频繁，并召唤裂隙螨。")
                    .withStyle(ChatFormatting.GRAY));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.rift_echoes.manual").withStyle(ChatFormatting.LIGHT_PURPLE));
    }
}
