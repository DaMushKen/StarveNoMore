package net.damushken.starve_no_more.datagen;

import net.damushken.starve_no_more.StarveNoMore;
import net.damushken.starve_no_more.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModEntityTagProvider extends EntityTypeTagsProvider {
    public ModEntityTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, StarveNoMore.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {





        tag(ModTags.Entities.CAN_SPAWN_FROM_BONEMEAL)
                .add(EntityTypeIds.PIG)
                .add(EntityTypeIds.SHEEP)
                .add(EntityTypeIds.CHICKEN)
                .add(EntityTypeIds.COW)
                .add(EntityTypeIds.RABBIT);





        tag(ModTags.Entities.CAN_PLUMP)
                .add(EntityTypeIds.COW)
                .add(EntityTypeIds.GOAT)
                .add(EntityTypeIds.MOOSHROOM)
                .add(EntityTypeIds.SHEEP)
                .add(EntityTypeIds.PIG)
                .add(EntityTypeIds.CHICKEN)
                .add(EntityTypeIds.RABBIT)
                .add(EntityTypeIds.HOGLIN);





    }
}
