package net.damushken.starve_no_more.command;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.storage.LevelResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger("starvenomore-config");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();





    // CONSTANTS
    public static final int CAP_MIN = 5;
    public static final int CAP_MAX = 100;
    public static final int CREATURE_DEFAULT = 45;
    public static final int AXOLOTLS_DEFAULT = 10;
    public static final int WATER_CREATURE_DEFAULT = 20;
    public static final int WATER_AMBIENT_DEFAULT = 35;

    public static final boolean SPAWN_BABY_ON_BONEMEAL_DEFAULT = true;

    public static final float BONEMEAL_CHANCE_MIN = 0.05f;
    public static final float BONEMEAL_CHANCE_MAX = 1.0f;
    public static final float SPAWN_BABY_ON_BONEMEAL_CHANCE_DEFAULT = 0.15f;

    public static final float CHUNK_CHANCE_MIN = 0.2f;
    public static final float CHUNK_CHANCE_MAX = 0.5f;
    public static final float ON_CHUNK_SPAWN_CHANCE_DEFAULT = 0.3f;

    public static final boolean DAWN_BREEDABLE_OFFSPRINGS_DEFAULT = true;
    public static final float DAWN_CHANCE_MIN = 0.05f;
    public static final float DAWN_CHANCE_MAX = 1.0f;
    public static final float DAWN_BREEDABLE_OFFSPRINGS_CHANCE_DEFAULT = 0.20f;

    public static final int DAWN_MAX_MIN = 2;
    public static final int DAWN_MAX_MAX = 5;
    public static final int DAWN_BREEDABLE_MAX_OFFSPRINGS_DEFAULT = 3;

    public static final int DAWN_BREEDABLE_MAX_TICKS_MIN = 2400; //2 min
    public static final int DAWN_BREEDABLE_MAX_TICKS_MAX = 12000; //10 min
    public static final int DAWN_BREEDABLE_MAX_TICKS_DEFAULT = 4800; //4 min

    public static final boolean DO_ON_HAYBALE_FASTER_BABY_GROWTH_DEFAULT = true;
    public static final int HAYBALE_MULTIPLIER_MIN = 10;
    public static final int HAYBALE_MULTIPLIER_MAX = 100;
    public static final int ON_HAYBALE_FASTER_BABY_GROWTH_MULTIPLIER_DEFAULT = 30; // stored as percent

    public static final boolean DO_PLUMP_DEFAULT = true;
    public static final float PLUMP_SCALE_MIN = 1.25f;
    public static final float PLUMP_SCALE_MAX = 2.0f;
    public static final float PLUMP_SCALE_DEFAULT = 1.25f;

    public static final float PLUMP_DROPS_MULTIPLIER_MIN = 1.25f;
    public static final float PLUMP_DROPS_MULTIPLIER_MAX = 2.0f;
    public static final float PLUMP_DROPS_MULTIPLIER_DEFAULT = 1.5f;

    public static final int PLUMP_DAYS_MIN = 1;
    public static final int PLUMP_DAYS_MAX = 5;
    public static final int PLUMP_DAYS_DEFAULT = 2;

    public static final boolean DO_GOATS_DROP_AND_PLUMP_DEFAULT = true;

    public static final boolean DO_WILD_PLUMP_DEFAULT = false;





    // PERSISTED VALUES
    public int creatureMaxCapacity = CREATURE_DEFAULT;
    public int axolotlsMaxCapacity = AXOLOTLS_DEFAULT;
    public int waterCreatureMaxCapacity = WATER_CREATURE_DEFAULT;
    public int waterAmbientMaxCapacity = WATER_AMBIENT_DEFAULT;

    public boolean spawnBabyOnBonemeal = SPAWN_BABY_ON_BONEMEAL_DEFAULT;
    public float spawnBabyOnBonemealChance = SPAWN_BABY_ON_BONEMEAL_CHANCE_DEFAULT;

    public float onChunkSpawnChance = ON_CHUNK_SPAWN_CHANCE_DEFAULT;

    public boolean dawnBreedableOffsprings = DAWN_BREEDABLE_OFFSPRINGS_DEFAULT;
    public float dawnBreedableOffspringsChance = DAWN_BREEDABLE_OFFSPRINGS_CHANCE_DEFAULT;
    public int dawnBreedableMaxOffsprings = DAWN_BREEDABLE_MAX_OFFSPRINGS_DEFAULT;
    public int dawnBreedableMaxTicks = DAWN_BREEDABLE_MAX_TICKS_DEFAULT;

    public boolean doOnHaybaleFasterBabyGrowth = DO_ON_HAYBALE_FASTER_BABY_GROWTH_DEFAULT;
    public int onHaybaleFasterBabyGrowthMultiplier = ON_HAYBALE_FASTER_BABY_GROWTH_MULTIPLIER_DEFAULT;

    public boolean doPlump = DO_PLUMP_DEFAULT;
    public float plumpScale = PLUMP_SCALE_DEFAULT;
    public float plumpDropsMultiplier = PLUMP_DROPS_MULTIPLIER_DEFAULT;
    public int plumpDays = PLUMP_DAYS_DEFAULT;

    public boolean doGoatsDropAndPlump = DO_GOATS_DROP_AND_PLUMP_DEFAULT;

    public boolean doWildPlump = DO_WILD_PLUMP_DEFAULT;





    // PER WORLD SINGLETON
    private static volatile ModConfig instance;
    private static Path activeConfigPath;

    



    public static ModConfig get() {
        ModConfig current = instance;
        if (current == null) {
            LOGGER.warn("ModConfig.get() called before config was loaded. " +
                    "Using temporary defaults. This should not happen; report if seen repeatedly.");
            return new ModConfig();
        }
        return current;
    }

    /** Called from ServerAboutToStartEvent */
    public static void loadForServer(MinecraftServer server) {
        Path worldRoot = server.getWorldPath(LevelResource.ROOT);
        activeConfigPath = worldRoot.resolve("starvenomore.json");

        ModConfig loaded;
        if (Files.exists(activeConfigPath)) {
            try (Reader reader = Files.newBufferedReader(activeConfigPath)) {
                loaded = GSON.fromJson(reader, ModConfig.class);
                if (loaded == null) loaded = new ModConfig();
                LOGGER.info("Loaded per-world config from {}", activeConfigPath);
            } catch (IOException | JsonParseException e) {
                LOGGER.error("Failed to read world config, using defaults", e);
                loaded = new ModConfig();
            }

            // Guard against hand-edited values
            loaded.creatureMaxCapacity = (int) Mth.clampedLerp(loaded.creatureMaxCapacity, CAP_MIN, CAP_MAX);
            loaded.axolotlsMaxCapacity = (int) Mth.clampedLerp(loaded.axolotlsMaxCapacity, CAP_MIN, CAP_MAX);
            loaded.waterCreatureMaxCapacity = (int) Mth.clampedLerp(loaded.waterCreatureMaxCapacity, CAP_MIN, CAP_MAX);
            loaded.waterAmbientMaxCapacity = (int) Mth.clampedLerp(loaded.waterAmbientMaxCapacity, CAP_MIN, CAP_MAX);

            loaded.spawnBabyOnBonemealChance = Mth.clampedLerp(loaded.spawnBabyOnBonemealChance, BONEMEAL_CHANCE_MIN, BONEMEAL_CHANCE_MAX);

            loaded.onChunkSpawnChance = Mth.clampedLerp(loaded.onChunkSpawnChance, CHUNK_CHANCE_MIN, CHUNK_CHANCE_MAX);

            loaded.dawnBreedableOffspringsChance = Mth.clampedLerp(loaded.dawnBreedableOffspringsChance, DAWN_CHANCE_MIN, DAWN_CHANCE_MAX);
            loaded.dawnBreedableMaxOffsprings = (int) Mth.clampedLerp(loaded.dawnBreedableMaxOffsprings, DAWN_MAX_MIN, DAWN_MAX_MAX);
            loaded.dawnBreedableMaxTicks = (int) Mth.clampedLerp(loaded.dawnBreedableMaxTicks, DAWN_BREEDABLE_MAX_TICKS_MIN, DAWN_BREEDABLE_MAX_TICKS_MAX);

            loaded.onHaybaleFasterBabyGrowthMultiplier = (int) Mth.clampedLerp(loaded.onHaybaleFasterBabyGrowthMultiplier, HAYBALE_MULTIPLIER_MIN, HAYBALE_MULTIPLIER_MAX);

            loaded.plumpScale = Mth.clampedLerp(loaded.plumpScale, PLUMP_SCALE_MIN, PLUMP_SCALE_MAX);
            loaded.plumpDropsMultiplier = Mth.clampedLerp(loaded.plumpDropsMultiplier, PLUMP_DROPS_MULTIPLIER_MIN, PLUMP_DROPS_MULTIPLIER_MAX);
            loaded.plumpDays = (int) Mth.clampedLerp(loaded.plumpDays, PLUMP_DAYS_MIN, PLUMP_DAYS_MAX);

            instance = loaded;
        } else {
            instance = new ModConfig();
            instance.save();
            LOGGER.info("Created new per-world config at {}", activeConfigPath);
        }
    }

    /** Called from ServerStoppingEvent, to release state between worlds */
    public static void unload() {
        instance = null;
        activeConfigPath = null;
    }

    public void save() {
        if (activeConfigPath == null) {
            LOGGER.warn("save() called with no active world config path, skipping");
            return;
        }
        try {
            Files.createDirectories(activeConfigPath.getParent());
            try (Writer writer = Files.newBufferedWriter(activeConfigPath)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to save world config", e);
        }
    }
}
