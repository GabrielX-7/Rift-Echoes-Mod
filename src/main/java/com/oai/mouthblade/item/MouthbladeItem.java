package com.oai.mouthblade.item;

import com.oai.mouthblade.MouthbladeMod;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import java.util.List;
import net.minecraft.util.RandomSource;

public class MouthbladeItem extends SwordItem {
    private static final String XP = "MouthbladeXP";
    private static final String LEVEL = "MouthbladeLevel";
    private static final String KILLS = "MouthbladeKills";
    private static final String CHATTER = "MouthbladeChatter";

    private static final List<String> QUIPS = List.of(
            "漂亮！我宣布你今天暂时不是废物。",
            "这一刀有我的三成功劳，记得写进族谱。",
            "敌人倒下了。你的自信倒是先起来了。",
            "别停，我还没看够他们挨揍。",
            "你负责挥，我负责帅。分工明确。",
            "刚才那下不错，我差点以为你会玩了。",
            "我闻到了经验值的味道。像烤土豆。"
    );

    public MouthbladeItem(Item.Properties properties) {
        super(Tiers.DIAMOND, 4, -2.2F, properties);
    }

    public static int getLevel(ItemStack stack) {
        return stack.getOrCreateTag().getInt(LEVEL) + 1;
    }

    public static int getXp(ItemStack stack) {
        return stack.getOrCreateTag().getInt(XP);
    }

    public static int getKills(ItemStack stack) {
        return stack.getOrCreateTag().getInt(KILLS);
    }

    public static void grantBondXp(ItemStack stack, Player player, int amount) {
        var tag = stack.getOrCreateTag();
        int level = tag.getInt(LEVEL);
        int xp = tag.getInt(XP) + amount;
        int needed = 80 + level * 65;
        while (xp >= needed && level < 9) {
            xp -= needed;
            level++;
            needed = 80 + level * 65;
            player.displayClientMessage(Component.literal("「万象」：").withStyle(ChatFormatting.LIGHT_PURPLE)
                    .append(Component.literal("升级了！现在我是 Lv." + (level + 1) + "。你也沾点光吧。")
                            .withStyle(ChatFormatting.GOLD)), true);
            player.level().playSound(null, player.blockPosition(),
                    net.minecraft.sounds.SoundEvents.PLAYER_LEVELUP, net.minecraft.sounds.SoundSource.PLAYERS, 0.7F, 1.3F);
        }
        tag.putInt(XP, xp);
        tag.putInt(LEVEL, level);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (attacker instanceof Player player && !player.level().isClientSide) {
            int count = stack.getOrCreateTag().getInt(CHATTER) + 1;
            stack.getOrCreateTag().putInt(CHATTER, count);
            if (count % 3 == 0) {
                String line = QUIPS.get(player.getRandom().nextInt(QUIPS.size()));
                player.displayClientMessage(Component.literal("「万象」：" + line).withStyle(ChatFormatting.LIGHT_PURPLE), true);
            }
            if (getLevel(stack) >= 4 && player.getRandom().nextFloat() < 0.08F) {
                target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 50, 0));
                player.displayClientMessage(Component.literal("「万象」：给它打个高光，方便你找回面子。").withStyle(ChatFormatting.AQUA), true);
            }
        }
        return result;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            int rank = getLevel(stack);
            player.getCooldowns().addCooldown(this, Math.max(80, 240 - rank * 12));
            RandomSource random = player.getRandom();
            int roll = random.nextInt(rank >= 5 ? 6 : 5);
            String line;
            switch (roll) {
                case 0 -> {
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 240 + rank * 30, Math.min(2, rank / 3)));
                    player.addEffect(new MobEffectInstance(MobEffects.JUMP, 180, 1));
                    line = "坐稳了！本剑牌弹射起步！";
                }
                case 1 -> {
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 160 + rank * 20, Math.min(1, rank / 5)));
                    line = "启动暴力协助模式。免责声明：后果自负。";
                }
                case 2 -> {
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100 + rank * 15, 0));
                    player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 240, 0));
                    line = "给你贴了个创可贴。别问创可贴为什么会发光。";
                }
                case 3 -> {
                    Vec3 look = player.getLookAngle();
                    Vec3 destination = player.position().add(look.scale(3.5 + rank * 0.35));
                    BlockPos pos = BlockPos.containing(destination);
                    if (level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()
                            && level.getBlockState(pos.above()).getCollisionShape(level, pos.above()).isEmpty()) {
                        player.teleportTo(destination.x, destination.y, destination.z);
                        line = "空间折叠！晕不晕？我反正不晕，我没脑子。";
                    } else {
                        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 1));
                        line = "前面堵车，改为给你套个防护罩。";
                    }
                }
                case 4 -> {
                    player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 300, 0));
                    if (rank >= 3) player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0));
                    line = "火焰免疫已开。现在你可以自信地走错岩浆路了。";
                }
                default -> {
                    if (level instanceof ServerLevel server) {
                        LightningBolt bolt = net.minecraft.world.entity.EntityType.LIGHTNING_BOLT.create(server);
                        if (bolt != null) {
                            bolt.moveTo(player.position().add(player.getLookAngle().scale(5)));
                            server.addFreshEntity(bolt);
                        }
                    }
                    line = "天罚！我说是天罚就是天罚！";
                }
            }
            player.displayClientMessage(Component.literal("「万象」：" + line).withStyle(ChatFormatting.LIGHT_PURPLE), true);
            level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.AMETHYST_BLOCK_CHIME,
                    net.minecraft.sounds.SoundSource.PLAYERS, 0.8F, 0.8F + random.nextFloat() * 0.5F);
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, net.minecraft.world.item.TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.literal("「万象」：我不是武器，我是你的上级。").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC));
        tooltip.add(Component.literal("羁绊 Lv." + getLevel(stack) + "  |  击杀 " + getKills(stack) + "  |  XP " + getXp(stack))
                .withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.literal("右键：随机释放一种魔法（冷却随等级缩短）").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("击杀生物积累羁绊，解锁更离谱的能力。").withStyle(ChatFormatting.DARK_AQUA));
    }
}