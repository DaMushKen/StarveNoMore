package net.damushken.starve_no_more.util;

import com.mojang.serialization.MapCodec;
import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.MobSpawnSettingsBuilder;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class SpawnBoost implements BiomeModifier {

    private static final int WEIGHT = 1;
    private static final int MIN_GROUP_SIZE = 2;
    private static final int MAX_GROUP_SIZE = 5;

    private static final List<EntityType<?>> BOOSTED_MOBS = List.of(
            EntityTypes.COW,
            EntityTypes.SHEEP,
            EntityTypes.CHICKEN,
            EntityTypes.PIG);

    private static final Set<ResourceKey<Biome>> BOOSTED_BIOMES = Set.of(
            Biomes.OLD_GROWTH_BIRCH_FOREST,
            Biomes.BIRCH_FOREST,
            Biomes.DARK_FOREST,
            Biomes.FLOWER_FOREST,
            Biomes.WINDSWEPT_FOREST,
            Biomes.WINDSWEPT_HILLS,
            Biomes.WINDSWEPT_GRAVELLY_HILLS,
            Biomes.FOREST,
            Biomes.PLAINS,
            Biomes.BADLANDS,
            Biomes.ERODED_BADLANDS,
            Biomes.SUNFLOWER_PLAINS,
            Biomes.WOODED_BADLANDS,
            Biomes.SWAMP,
            Biomes.WINDSWEPT_SAVANNA,
            Biomes.SAVANNA,
            Biomes.SPARSE_JUNGLE,
            Biomes.TAIGA,
            Biomes.SNOWY_TAIGA,
            Biomes.OLD_GROWTH_SPRUCE_TAIGA,
            Biomes.OLD_GROWTH_PINE_TAIGA,
            Biomes.SAVANNA_PLATEAU,
            Biomes.JUNGLE,
            Biomes.BAMBOO_JUNGLE);

    // REGISTRATION
    private static final DeferredRegister<MapCodec<? extends BiomeModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, StarveNoMore.MOD_ID);

    private static final Supplier<MapCodec<SpawnBoost>> CODEC =
            SERIALIZERS.register("boost_creature_spawns", () -> MapCodec.unit(SpawnBoost::new));

    public static void register(IEventBus modEventBus) {
        SERIALIZERS.register(modEventBus);
    }

    // MODIFICATION
    @Override
    public void modify(RegistryAccess registries, Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD) return;
        if (!biome.unwrapKey().map(BOOSTED_BIOMES::contains).orElse(false)) return;

        MobSpawnSettingsBuilder spawnSettings = builder.getMobSpawnSettings();

        // Boost
        for (EntityType<?> type : BOOSTED_MOBS) {
            for (MobCategory category : MobCategory.values()) {
                var spawner = spawnSettings.getSpawner(category);
                if (spawner == null) continue;
                spawner.removeIf(entry -> entry.value().type() == type);
            }
            spawnSettings.addSpawn(type, WEIGHT, new UniformInt(MIN_GROUP_SIZE, MAX_GROUP_SIZE));
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC.get();
    }
}
