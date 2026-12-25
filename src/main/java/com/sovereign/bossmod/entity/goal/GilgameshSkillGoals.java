package com.sovereign.bossmod.entity.goal;

import com.sovereign.bossmod.entity.SovereignAureliusEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.AABB;

import java.util.List;

/**
 * Kumpulan AI Goal bergaya Gilgamesh untuk Sovereign Aurelius.
 */
public final class GilgameshSkillGoals {
    private GilgameshSkillGoals() {}

    public static class GateOfBabylonGoal extends Goal {
        private final SovereignAureliusEntity boss;
        private final int cooldownTicks;
        private final float damage;
        private final int projectileCount;
        private final double radius;
        private int timer;

        public GateOfBabylonGoal(SovereignAureliusEntity boss, int cooldownTicks, float damage, int projectileCount, double radius) {
            this.boss = boss;
            this.cooldownTicks = cooldownTicks;
            this.damage = damage;
            this.projectileCount = projectileCount;
            this.radius = radius;
        }

        @Override
        public boolean canUse() {
            return boss.getTarget() != null && timer-- <= 0;
        }

        @Override
        public void start() {
            timer = cooldownTicks;
            boss.setActiveSkillAnimation("gate_of_babylon");
            if (boss.level() instanceof ServerLevel serverLevel) {
                for (int i = 0; i < projectileCount; i++) {
                    double angle = (Math.PI * 2.0D / projectileCount) * i;
                    double px = boss.getX() + Math.cos(angle) * 3.5D;
                    double py = boss.getY() + 2.4D + Math.sin(angle * 2.0D) * 0.8D;
                    double pz = boss.getZ() + Math.sin(angle) * 3.5D;
                    serverLevel.sendParticles(ParticleTypes.FLAME, px, py, pz, 6, 0.1D, 0.1D, 0.1D, 0.05D);
                }
                List<LivingEntity> targets = serverLevel.getEntitiesOfClass(
                    LivingEntity.class, new AABB(boss.blockPosition()).inflate(radius), e -> e != boss
                );
                for (LivingEntity target : targets) {
                    target.hurt(boss.damageSources().mobAttack(boss), damage);
                }
            }
        }
    }

    public static class EnkiduChainsGoal extends Goal {
        private final SovereignAureliusEntity boss;
        private final int cooldownTicks;
        private final float damage;
        private final double radius;
        private int timer;

        public EnkiduChainsGoal(SovereignAureliusEntity boss, int cooldownTicks, float damage, double radius) {
            this.boss = boss;
            this.cooldownTicks = cooldownTicks;
            this.damage = damage;
            this.radius = radius;
        }

        @Override
        public boolean canUse() {
            return boss.getTarget() != null && timer-- <= 0;
        }

        @Override
        public void start() {
            timer = cooldownTicks;
            boss.setActiveSkillAnimation("enkidu");
            if (boss.level() instanceof ServerLevel serverLevel) {
                List<LivingEntity> targets = serverLevel.getEntitiesOfClass(
                    LivingEntity.class, new AABB(boss.blockPosition()).inflate(radius), e -> e != boss
                );
                for (LivingEntity target : targets) {
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 4));
                    target.hurt(boss.damageSources().magic(), damage);
                    serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, target.getX(), target.getY() + 1.0D, target.getZ(), 20, 0.6D, 0.9D, 0.6D, 0.08D);
                }
            }
        }
    }

    public static class VimanaStrikeGoal extends Goal {
        private final SovereignAureliusEntity boss;
        private final int cooldownTicks;
        private final float damage;
        private final double radius;
        private int timer;

        public VimanaStrikeGoal(SovereignAureliusEntity boss, int cooldownTicks, float damage, double radius) {
            this.boss = boss;
            this.cooldownTicks = cooldownTicks;
            this.damage = damage;
            this.radius = radius;
        }

        @Override
        public boolean canUse() {
            return boss.getCurrentPhase() >= 2 && boss.getTarget() != null && timer-- <= 0;
        }

        @Override
        public void start() {
            timer = cooldownTicks;
            if (boss.level() instanceof ServerLevel serverLevel) {
                List<LivingEntity> targets = serverLevel.getEntitiesOfClass(
                    LivingEntity.class, new AABB(boss.blockPosition()).inflate(radius), e -> e != boss
                );
                for (LivingEntity target : targets) {
                    target.hurt(boss.damageSources().lightningBolt(), damage);
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 1));
                }
            }
        }
    }

    public static class EnumaElishGoal extends Goal {
        private final SovereignAureliusEntity boss;
        private final int cooldownTicks;
        private final float damage;
        private final double radius;
        private final boolean destroyTerrain;
        private int timer;

        public EnumaElishGoal(SovereignAureliusEntity boss, int cooldownTicks, float damage, double radius, boolean destroyTerrain) {
            this.boss = boss;
            this.cooldownTicks = cooldownTicks;
            this.damage = damage;
            this.radius = radius;
            this.destroyTerrain = destroyTerrain;
        }

        @Override
        public boolean canUse() {
            return boss.getCurrentPhase() >= 3 && boss.getTarget() != null && timer-- <= 0;
        }

        @Override
        public void start() {
            timer = cooldownTicks;
            boss.setActiveSkillAnimation("enuma_elish");
            boss.openWeakWindowTicks(120);
            if (boss.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER, boss.getX(), boss.getY() + 2.0D, boss.getZ(), 12, 3.0D, 2.0D, 3.0D, 0.2D);
                if (destroyTerrain) {
                    serverLevel.explode(boss, boss.getX(), boss.getY() + 1.0D, boss.getZ(), 4.5F, false, net.minecraft.world.level.Level.ExplosionInteraction.MOB);
                }
                List<LivingEntity> targets = serverLevel.getEntitiesOfClass(
                    LivingEntity.class, new AABB(boss.blockPosition()).inflate(radius), e -> e != boss
                );
                for (LivingEntity target : targets) {
                    target.addEffect(new MobEffectInstance(MobEffects.WITHER, 160, 2));
                    target.hurt(boss.damageSources().indirectMagic(boss, boss), damage);
                }
            }
        }
    }
}
