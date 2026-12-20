package net.damushken.starve_no_more.util;

import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {



    public static class Blocks {



        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(StarveNoMore.MOD_ID, name));
        }



    }





    public static class Items {



        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(StarveNoMore.MOD_ID, name));
        }



    }





    public static class Entities {



        public static final TagKey<EntityType<?>> CAN_SPAWN_FROM_BONEMEAL = createTag("can_spawn_from_bonemeal");

        public static final TagKey<EntityType<?>> CAN_PLUMP = createTag("can_plump");



        private static TagKey<EntityType<?>> createTag(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(StarveNoMore.MOD_ID, name));
        }



    }

}
