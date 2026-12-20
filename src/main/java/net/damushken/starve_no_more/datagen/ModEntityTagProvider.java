package net.damushken.starve_no_more.datagen;

import net.damushken.starve_no_more.StarveNoMore;
import net.damushken.starve_no_more.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModEntityTagProvider extends EntityTypeTagsProvider {
    public ModEntityTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, StarveNoMore.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {





        tag(ModTags.Entities.CAN_SPAWN_FROM_BONEMEAL)
                .add(EntityType.PIG)
                .add(EntityType.SHEEP)
                .add(EntityType.CHICKEN)
                .add(EntityType.COW)
                .add(EntityType.RABBIT);





        tag(ModTags.Entities.CAN_PLUMP)
                .add(EntityType.COW)
                .add(EntityType.GOAT)
                .add(EntityType.MOOSHROOM)
                .add(EntityType.SHEEP)
                .add(EntityType.PIG)
                .add(EntityType.CHICKEN)
                .add(EntityType.RABBIT)
                .add(EntityType.HOGLIN);





    }
}
