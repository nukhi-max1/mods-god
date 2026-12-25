package com.sovereign.bossmod;

import com.sovereign.bossmod.client.SovereignAureliusRenderer;
import com.sovereign.bossmod.entity.SovereignAureliusEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import software.bernie.geckolib.GeckoLib;

@Mod(SovereignBossMod.MOD_ID)
public class SovereignBossMod {
    public static final String MOD_ID = "sovereign_boss";

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MOD_ID);

    public static final RegistryObject<EntityType<SovereignAureliusEntity>> BOSS_ENTITY =
        ENTITY_TYPES.register("sovereign_aurelius", () ->
            EntityType.Builder.of(SovereignAureliusEntity::new, MobCategory.MONSTER)
                .sized(0.94F, 2.63F)
                .fireImmune()
                .build(MOD_ID + ":sovereign_aurelius")
        );

    public SovereignBossMod() {
        GeckoLib.initialize();
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITY_TYPES.register(modEventBus);
        modEventBus.addListener(this::registerAttributes);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(BOSS_ENTITY.get(), SovereignAureliusEntity.createAttributes().build());
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(BOSS_ENTITY.get(), SovereignAureliusRenderer::new);
        }
    }
}
