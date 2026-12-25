package com.sovereign.bossmod.combat;

import com.sovereign.bossmod.entity.SovereignAureliusEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Sistem Infinite Defense untuk Sovereign Aurelius.
 * Mode Bypass: mythic_tag_only
 */
public final class InfiniteDefenseHandler {
    public static final boolean ENABLED = true;
    public static final boolean BLOCK_NORMAL = true;
    public static final boolean BLOCK_PROJECTILES = true;
    public static final boolean BLOCK_EXPLOSIONS = true;
    public static final boolean BLOCK_MAGIC = false;
    public static final int REFLECT_PERCENT = 15;
    public static final TagKey<Item> BYPASS_ITEM_TAG =
        TagKey.create(Registries.ITEM, new ResourceLocation("sovereign_boss", "divine_slayer"));

    private InfiniteDefenseHandler() {}

    public static boolean shouldAllowDamage(SovereignAureliusEntity boss, DamageSource source, float amount, boolean weakWindowOpen) {
        if (!ENABLED) return true;
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;

        String bypassMode = "mythic_tag_only";
        if ("admin_command_only".equals(bypassMode)) {
            return false;
        }
        if ("true_damage_only".equals(bypassMode)) {
            return source.is(DamageTypeTags.BYPASSES_ARMOR);
        }
        if ("post_ultimate_window".equals(bypassMode)) {
            return weakWindowOpen || source.is(DamageTypeTags.BYPASSES_ARMOR);
        }
        if ("mythic_tag_only".equals(bypassMode)) {
            Entity attacker = source.getEntity();
            if (attacker instanceof LivingEntity living) {
                ItemStack held = living.getMainHandItem();
                if (held.is(BYPASS_ITEM_TAG)) return true;
            }
            return false;
        }

        if (BLOCK_PROJECTILES && source.is(DamageTypeTags.IS_PROJECTILE)) return false;
        if (BLOCK_EXPLOSIONS && source.is(DamageTypeTags.IS_EXPLOSION)) return false;
        if (BLOCK_MAGIC && source.is(DamageTypeTags.WITCH_RESISTANT_TO)) return false;
        return !BLOCK_NORMAL;
    }

    public static void onBlockedHit(SovereignAureliusEntity boss, DamageSource source, float incoming) {
        if (boss.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.WAX_ON, boss.getX(), boss.getY() + 1.4D, boss.getZ(), 18, 0.8D, 1.0D, 0.8D, 0.15D);
            boss.playSound(SoundEvents.ANVIL_LAND, 0.85F, 1.75F);
        }
        if (REFLECT_PERCENT > 0 && source.getEntity() instanceof LivingEntity attacker) {
            float reflected = incoming * (REFLECT_PERCENT / 100.0F);
            attacker.hurt(boss.damageSources().magic(), reflected);
        }
    }
}
