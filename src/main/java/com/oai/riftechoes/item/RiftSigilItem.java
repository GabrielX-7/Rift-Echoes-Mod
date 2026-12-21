package com.oai.riftechoes.item;

import com.oai.riftechoes.entity.ModEntities;
import com.oai.riftechoes.entity.RiftStalker;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import java.util.List;
import javax.annotation.Nullable;

public class RiftSigilItem extends Item {
    public RiftSigilItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.rift_echoes.sigil").withStyle(ChatFormatting.LIGHT_PURPLE));
        tooltip.add(Component.translatable("tooltip.rift_echoes.sigil_warning").withStyle(ChatFormatting.DARK_RED));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        if (player == null) return InteractionResult.PASS;
        if (player.getCooldowns().isOnCooldown(this)) return InteractionResult.FAIL;

        BlockPos spawnPos = context.getClickedPos().relative(context.getClickedFace());
        if (context.getClickedFace() != Direction.UP) spawnPos = spawnPos.above();

        if (level.isClientSide) return InteractionResult.SUCCESS;

        RiftStalker boss = ModEntities.RIFT_STALKER.get().create(level);
        if (boss == null) return InteractionResult.FAIL;
        boss.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D,
                player.getYRot(), 0.0F);
        boss.setTarget(player);
        boss.setPersistenceRequired();

        AABB spawnBox = boss.getBoundingBox();
        if (!level.noCollision(boss, spawnBox) || !level.addFreshEntity(boss)) {
            player.displayClientMessage(Component.translatable("message.rift_echoes.no_room"), true);
            return InteractionResult.FAIL;
        }

        if (!player.getAbilities().instabuild) stack.shrink(1);
        player.getCooldowns().addCooldown(this, 20 * 12);
        level.playSound(null, spawnPos, SoundEvents.END_PORTAL_SPAWN, SoundSource.PLAYERS, 0.9F, 0.7F);
        player.displayClientMessage(Component.translatable("message.rift_echoes.summoned"), true);
        return InteractionResult.CONSUME;
    }
}
