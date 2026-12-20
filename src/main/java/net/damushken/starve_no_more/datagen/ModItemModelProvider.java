package net.damushken.starve_no_more.datagen;

import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, StarveNoMore.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

    }
}
