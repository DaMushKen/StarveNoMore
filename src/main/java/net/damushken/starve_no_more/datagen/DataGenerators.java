package net.damushken.starve_no_more.datagen;

import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = StarveNoMore.MOD_ID)
public class DataGenerators {



    /*
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.addProvider(ModModelProvider::new);
    }
     */



    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.registries();

        event.addProvider(output -> new ModBlockTagProvider(output, lookupProvider));
        event.addProvider(output -> new ModItemTagProvider(output, lookupProvider));
        event.addProvider(output -> new ModEntityTagProvider(output, lookupProvider));
        event.addProvider(output -> new ModDataMapProvider(output, lookupProvider));
    }



}
