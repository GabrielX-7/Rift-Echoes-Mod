package com.oai.riftechoes.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import java.util.List;
import javax.annotation.Nullable;

public class RiftBladeItem extends SwordItem {
    public RiftBladeItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.rift_echoes.blade").withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.translatable("tooltip.rift_echoes.blade_ability").withStyle(ChatFormatting.AQUA));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack);
        }

        if (!level.isClientSide) {
            Vec3 forward = player.getLookAngle();
            Vec3 horizontal = new Vec3(forward.x, 0.0D, forward.z);
            if (horizontal.lengthSqr() < 0.001D) horizontal = new Vec3(0.0D, 0.0D, 1.0D);
            horizontal = horizontal.normalize();

            boolean dashed = false;
            double oldX = player.getX();
            double oldY = player.getY();
            double oldZ = player.getZ();
            for (int distance = 4; distance >= 1; distance--) {
                Vec3 offset = horizontal.scale(distance);
                AABB destination = player.getBoundingBox().move(offset.x, 0.0D, offset.z);
                if (level.noCollision(player, destination)) {
                    player.teleportTo(player.getX() + offset.x, player.getY(), player.getZ() + offset.z);
                    dashed = true;
                    break;
                }
            }

            if (dashed) {
                level.playSound(null, oldX, oldY, oldZ, SoundEvents.ENDERMAN_TELEPORT,
                        SoundSource.PLAYERS, 0.85F, 1.25F);
                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP,
                        SoundSource.PLAYERS, 0.9F, 0.8F);
                AABB hitArea = player.getBoundingBox().inflate(2.6D, 1.3D, 2.6D);
                for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, hitArea,
                        entity -> entity != player && entity.isAlive() && !player.isAlliedTo(entity))) {
                    target.hurt(player.damageSources().playerAttack(player), 8.0F);
                }
            }

            player.getCooldowns().addCooldown(this, 20 * 4);
            stack.hurtAndBreak(1, player, brokenPlayer -> brokenPlayer.broadcastBreakEvent(hand));
            player.awardStat(Stats.ITEM_USED.get(this));
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
