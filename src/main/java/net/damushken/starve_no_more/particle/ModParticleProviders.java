package net.damushken.starve_no_more.particle;

import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticleProviders {

    public static final DeferredRegister<ParticleProvider<?>> PROVIDERS =
            DeferredRegister.create(ClientRegistries.PARTICLE_PROVIDER, StarveNoMore.MOD_ID);

    public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> GOLDEN_HEART =
            PROVIDERS.register("golden_heart_particle", () ->
                    ParticleResources.instantiateSpriteParticleRegistration(
                            ModParticles.GOLDEN_HEART_PARTICLE.get(),
                            GoldenHeartParticle.Provider::new));

    public static void register(IEventBus modEventBus) {
        PROVIDERS.register(modEventBus);
    }
}
