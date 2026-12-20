package net.damushken.starve_no_more.particle;

import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, StarveNoMore.MOD_ID);





    public static final Supplier<SimpleParticleType> GOLDEN_HEART_PARTICLE =
            PARTICLE_TYPES.register("golden_heart_particle", () -> new SimpleParticleType(true));





    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }

}
