package com.oai.riftechoes.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class RiftStalker extends Monster {
    private final ServerBossEvent bossEvent;
    private boolean enraged = false;
    private int dashCooldown = 90;
    private int boltCooldown = 75;
    private int slamCooldown = 150;
    private int slamWindup = 0;

    public RiftStalker(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.bossEvent = new ServerBossEvent(
                this.getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS
        );
        this.bossEvent.setDarkenScreen(true);
        this.xpReward = 45;
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 190.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.29D)
                .add(Attributes.ATTACK_DAMAGE, 10.0D)
                .add(Attributes.ARMOR, 8.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.65D)
                .add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.12D, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.78D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.tickCount % 7 == 0) {
            ((ServerLevel) this.level()).sendParticles(ParticleTypes.SOUL, this.getX(), this.getY() + 1.0D, this.getZ(),
                    2, 0.28D, 0.48D, 0.28D, 0.015D);
        }

        if (!this.enraged && this.getHealth() <= this.getMaxHealth() * 0.5F) {
            enterEnragedPhase();
        }

        if (this.dashCooldown > 0) this.dashCooldown--;
        if (this.boltCooldown > 0) this.boltCooldown--;
        if (this.slamCooldown > 0) this.slamCooldown--;

        LivingEntity target = this.getTarget();
        if (target == null || !target.isAlive()) return;

        if (this.slamWindup > 0) {
            this.slamWindup--;
            ((ServerLevel) this.level()).sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
                    this.getX(), this.getY() + 0.15D, this.getZ(), 5,
                    0.8D, 0.05D, 0.8D, 0.015D);
            if (this.slamWindup == 0) performVoidSlam();
        } else if (this.slamCooldown <= 0 && this.distanceToSqr(target) <= 36.0D) {
            this.slamWindup = this.enraged ? 16 : 23;
            this.slamCooldown = this.enraged ? 115 : 165;
            this.level().playSound(null, this.blockPosition(), SoundEvents.WARDEN_SONIC_CHARGE,
                    SoundSource.HOSTILE, 0.9F, 0.65F);
        } else if (this.boltCooldown <= 0 && this.distanceToSqr(target) > 36.0D
                && this.distanceToSqr(target) < 576.0D) {
            fireRiftBolt(target);
            this.boltCooldown = this.enraged ? 48 : 82;
        }

        if (this.dashCooldown <= 0) {
            performRiftDash(target);
            this.dashCooldown = this.enraged ? 58 : 92;
        }
    }

    private void enterEnragedPhase() {
        this.enraged = true;
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.40D);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(14.0D);
        this.boltCooldown = Math.min(this.boltCooldown, 20);
        this.slamCooldown = Math.min(this.slamCooldown, 35);
        this.bossEvent.setName(net.minecraft.network.chat.Component.literal("裂隙猎手 · 狂暴"));
        this.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 8, 0));
        this.level().playSound(null, this.blockPosition(), SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 0.9F, 1.15F);
        ((ServerLevel) this.level()).sendParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 1.0D, this.getZ(),
                85, 1.1D, 1.0D, 1.1D, 0.25D);

        LivingEntity target = this.getTarget();
        if (target != null) {
            for (int i = 0; i < 3; i++) {
                Endermite minion = EntityType.ENDERMITE.create(this.level());
                if (minion == null) continue;
                double angle = (Math.PI * 2.0D * i) / 3.0D;
                minion.moveTo(this.getX() + Math.cos(angle) * 2.0D, this.getY(),
                        this.getZ() + Math.sin(angle) * 2.0D, this.getYRot(), 0.0F);
                minion.setTarget(target);
                this.level().addFreshEntity(minion);
            }
        }
    }

    private void fireRiftBolt(LivingEntity target) {
        ShulkerBullet bolt = new ShulkerBullet(this.level(), this, target, Direction.Axis.Y);
        bolt.setPos(this.getX(), this.getY() + 1.45D, this.getZ());
        this.level().addFreshEntity(bolt);
        this.level().playSound(null, this.blockPosition(), SoundEvents.SHULKER_SHOOT,
                SoundSource.HOSTILE, 0.85F, this.enraged ? 0.75F : 0.95F);
        ((ServerLevel) this.level()).sendParticles(ParticleTypes.PORTAL,
                this.getX(), this.getY() + 1.4D, this.getZ(), 18, 0.25D, 0.25D, 0.25D, 0.08D);
    }

    private void performVoidSlam() {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        serverLevel.sendParticles(ParticleTypes.EXPLOSION, this.getX(), this.getY() + 0.4D,
                this.getZ(), 2, 0.3D, 0.1D, 0.3D, 0.0D);
        serverLevel.sendParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 0.2D,
                this.getZ(), 75, 2.4D, 0.15D, 2.4D, 0.18D);
        this.level().playSound(null, this.blockPosition(), SoundEvents.GENERIC_EXPLODE,
                SoundSource.HOSTILE, 1.0F, 0.72F);
        AABB area = this.getBoundingBox().inflate(5.0D, 2.0D, 5.0D);
        for (LivingEntity victim : this.level().getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity != this && entity.isAlive() && !this.isAlliedTo(entity))) {
            double distance = Math.max(0.1D, this.distanceTo(victim));
            if (distance > 5.2D) continue;
            float damage = this.enraged ? 15.0F : 10.0F;
            victim.hurt(this.damageSources().mobAttack(this), damage);
            double pushX = (victim.getX() - this.getX()) / distance;
            double pushZ = (victim.getZ() - this.getZ()) / distance;
            victim.push(pushX * 1.35D, 0.55D, pushZ * 1.35D);
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 1));
        }
    }

    private void performRiftDash(LivingEntity target) {
        double distance = this.distanceToSqr(target);
        if (distance < 16.0D || distance > 400.0D) return;

        Vec3 behindTarget = target.position().subtract(target.getLookAngle().normalize().scale(2.4D));
        AABB destinationBox = this.getBoundingBox().move(
                behindTarget.x - this.getX(), target.getY() - this.getY(), behindTarget.z - this.getZ()
        );
        if (!this.level().noCollision(this, destinationBox)) return;

        Vec3 oldPosition = this.position();
        ((ServerLevel) this.level()).sendParticles(ParticleTypes.PORTAL, oldPosition.x, oldPosition.y + 1.0D, oldPosition.z,
                28, 0.5D, 0.8D, 0.5D, 0.12D);
        this.teleportTo(behindTarget.x, target.getY(), behindTarget.z);
        this.lookAt(target, 180.0F, 30.0F);
        if (this.distanceTo(target) <= 3.4D) {
            target.hurt(this.damageSources().mobAttack(this), this.enraged ? 12.0F : 8.0F);
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 45, 1));
        }
        ((ServerLevel) this.level()).sendParticles(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY() + 1.0D, this.getZ(),
                22, 0.45D, 0.7D, 0.45D, 0.04D);
        this.level().playSound(null, this.blockPosition(), SoundEvents.ENDERMAN_TELEPORT,
                SoundSource.HOSTILE, 0.8F, 0.75F);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 0));
        }
        return hit;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide && source.getEntity() instanceof Player && !this.enraged
                && this.getHealth() - amount <= this.getMaxHealth() * 0.5F) {
            boolean result = super.hurt(source, amount);
            if (result && this.isAlive() && !this.enraged) enterEnragedPhase();
            return result;
        }
        return super.hurt(source, amount);
    }

    @Override
    public void customServerAiStep() {
        super.customServerAiStep();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("RiftEnraged", this.enraged);
        tag.putInt("RiftDashCooldown", this.dashCooldown);
        tag.putInt("RiftBoltCooldown", this.boltCooldown);
        tag.putInt("RiftSlamCooldown", this.slamCooldown);
        tag.putInt("RiftSlamWindup", this.slamWindup);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.enraged = tag.getBoolean("RiftEnraged");
        this.dashCooldown = tag.getInt("RiftDashCooldown");
        this.boltCooldown = tag.getInt("RiftBoltCooldown");
        this.slamCooldown = tag.getInt("RiftSlamCooldown");
        this.slamWindup = tag.getInt("RiftSlamWindup");
        if (this.enraged) {
            this.bossEvent.setName(net.minecraft.network.chat.Component.literal("裂隙猎手 · 狂暴"));
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.40D);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(14.0D);
        }
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }
}
