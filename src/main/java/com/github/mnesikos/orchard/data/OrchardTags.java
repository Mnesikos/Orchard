package com.github.mnesikos.orchard.data;

import com.github.mnesikos.orchard.Orchard;
import com.github.mnesikos.orchard.block.OrchardBlocks;
import com.github.mnesikos.orchard.item.OrchardItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class OrchardTags {
    public static class OrchardBlockTags extends BlockTagsProvider {
        public static final TagKey<Block> SPRING_CROPS = BlockTags.create(ResourceLocation.parse("sereneseasons:spring_crops"));
        public static final TagKey<Block> SUMMER_CROPS = BlockTags.create(ResourceLocation.parse("sereneseasons:summer_crops"));
        public static final TagKey<Block> AUTUMN_CROPS = BlockTags.create(ResourceLocation.parse("sereneseasons:autumn_crops"));
        public static final TagKey<Block> WINTER_CROPS = BlockTags.create(ResourceLocation.parse("sereneseasons:winter_crops"));
        public static final TagKey<Block> YEAR_ROUND_CROPS = BlockTags.create(ResourceLocation.parse("sereneseasons:year_round_crops"));

        public OrchardBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, Orchard.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(SPRING_CROPS).add(
                    OrchardBlocks.CHERRY_BUD.get(),
                    OrchardBlocks.LEMON_BUD.get(),
                    OrchardBlocks.LYCHEE_BUD.get(),
                    OrchardBlocks.PASSION_FRUIT_BUD.get(),
                    OrchardBlocks.CHERRY_SAPLING.get(),
                    OrchardBlocks.LEMON_SAPLING.get(),
                    OrchardBlocks.LYCHEE_SAPLING.get(),
                    OrchardBlocks.PASSION_FRUIT_SAPLING.get()
            );
            tag(SUMMER_CROPS).add(
                    OrchardBlocks.LEMON_BUD.get(),
                    OrchardBlocks.ORANGE_BUD.get(),
                    OrchardBlocks.PEACH_BUD.get(),
                    OrchardBlocks.MANGO_BUD.get(),
                    OrchardBlocks.BANANA_BUD.get(),
                    OrchardBlocks.LEMON_SAPLING.get(),
                    OrchardBlocks.ORANGE_SAPLING.get(),
                    OrchardBlocks.PEACH_SAPLING.get(),
                    OrchardBlocks.MANGO_SAPLING.get(),
                    OrchardBlocks.BANANA_SAPLING.get()
            );
            tag(AUTUMN_CROPS).add(
                    OrchardBlocks.RED_APPLE_BUD.get(),
                    OrchardBlocks.PLUM_BUD.get(),
                    OrchardBlocks.HAZELNUT_BUD.get(),
                    OrchardBlocks.PAWPAW_BUD.get(),
                    OrchardBlocks.STRIPPED_CINNAMON_LOG.get(),
                    OrchardBlocks.RED_APPLE_SAPLING.get(),
                    OrchardBlocks.PLUM_SAPLING.get(),
                    OrchardBlocks.HAZELNUT_SAPLING.get(),
                    OrchardBlocks.PAWPAW_SAPLING.get(),
                    OrchardBlocks.CINNAMON_SAPLING.get()
            );
            tag(WINTER_CROPS).add(
                    OrchardBlocks.STRIPPED_CINNAMON_LOG.get(),
                    OrchardBlocks.DRAGON_FRUIT_BUD.get(),
                    OrchardBlocks.CINNAMON_SAPLING.get(),
                    OrchardBlocks.DRAGON_FRUIT_SAPLING.get()
            );
            tag(YEAR_ROUND_CROPS).add(
                    OrchardBlocks.STARFRUIT_BUD.get(),
                    OrchardBlocks.STARFRUIT_SAPLING.get()
            );
            tag(BlockTags.BEE_GROWABLES).add(
                    OrchardBlocks.BANANA_BUD.get(),
                    OrchardBlocks.CHERRY_BUD.get(),
                    OrchardBlocks.DRAGON_FRUIT_BUD.get(),
                    OrchardBlocks.HAZELNUT_BUD.get(),
                    OrchardBlocks.LEMON_BUD.get(),
                    OrchardBlocks.LYCHEE_BUD.get(),
                    OrchardBlocks.MANGO_BUD.get(),
                    OrchardBlocks.ORANGE_BUD.get(),
                    OrchardBlocks.PASSION_FRUIT_BUD.get(),
                    OrchardBlocks.PAWPAW_BUD.get(),
                    OrchardBlocks.PEACH_BUD.get(),
                    OrchardBlocks.PLUM_BUD.get(),
                    OrchardBlocks.RED_APPLE_BUD.get(),
                    OrchardBlocks.STARFRUIT_BUD.get()
            );
            tag(BlockTags.SAPLINGS).add(
                    OrchardBlocks.BANANA_SAPLING.get(),
                    OrchardBlocks.CHERRY_SAPLING.get(),
                    OrchardBlocks.CINNAMON_SAPLING.get(),
                    OrchardBlocks.DRAGON_FRUIT_SAPLING.get(),
                    OrchardBlocks.HAZELNUT_SAPLING.get(),
                    OrchardBlocks.LEMON_SAPLING.get(),
                    OrchardBlocks.LYCHEE_SAPLING.get(),
                    OrchardBlocks.MANGO_SAPLING.get(),
                    OrchardBlocks.ORANGE_SAPLING.get(),
                    OrchardBlocks.PASSION_FRUIT_SAPLING.get(),
                    OrchardBlocks.PAWPAW_SAPLING.get(),
                    OrchardBlocks.PEACH_SAPLING.get(),
                    OrchardBlocks.PLUM_SAPLING.get(),
                    OrchardBlocks.RED_APPLE_SAPLING.get(),
                    OrchardBlocks.STARFRUIT_SAPLING.get()
            );
            tag(BlockTags.LOGS).add(
                    OrchardBlocks.CINNAMON_LOG.get(),
                    OrchardBlocks.STRIPPED_CINNAMON_LOG.get(),
                    OrchardBlocks.PASSION_FRUIT_STALK.get()
            );
            tag(BlockTags.MINEABLE_WITH_AXE).add(
                    OrchardBlocks.BANANA_CRATE.get(),
                    OrchardBlocks.CHERRY_CRATE.get(),
                    OrchardBlocks.CINNAMON_CRATE.get(),
                    OrchardBlocks.DRAGON_FRUIT_CRATE.get(),
                    OrchardBlocks.HAZELNUT_CRATE.get(),
                    OrchardBlocks.LEMON_CRATE.get(),
                    OrchardBlocks.LYCHEE_CRATE.get(),
                    OrchardBlocks.MANGO_CRATE.get(),
                    OrchardBlocks.ORANGE_CRATE.get(),
                    OrchardBlocks.PASSION_FRUIT_CRATE.get(),
                    OrchardBlocks.PAWPAW_CRATE.get(),
                    OrchardBlocks.PEACH_CRATE.get(),
                    OrchardBlocks.PLUM_CRATE.get(),
                    OrchardBlocks.RED_APPLE_CRATE.get(),
                    OrchardBlocks.STARFRUIT_CRATE.get()
            );
        }
    }

    public static class OrchardItemTags extends ItemTagsProvider {
        public static final TagKey<Item> SPRING_CROPS = ItemTags.create(ResourceLocation.parse("sereneseasons:spring_crops"));
        public static final TagKey<Item> SUMMER_CROPS = ItemTags.create(ResourceLocation.parse("sereneseasons:summer_crops"));
        public static final TagKey<Item> AUTUMN_CROPS = ItemTags.create(ResourceLocation.parse("sereneseasons:autumn_crops"));
        public static final TagKey<Item> WINTER_CROPS = ItemTags.create(ResourceLocation.parse("sereneseasons:winter_crops"));
        public static final TagKey<Item> YEAR_ROUND_CROPS = ItemTags.create(ResourceLocation.parse("sereneseasons:year_round_crops"));

        public OrchardItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, BlockTagsProvider blockTags, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, blockTags.contentsGetter(), Orchard.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            copy(OrchardBlockTags.SPRING_CROPS, SPRING_CROPS);
            copy(OrchardBlockTags.SUMMER_CROPS, SUMMER_CROPS);
            copy(OrchardBlockTags.AUTUMN_CROPS, AUTUMN_CROPS);
            copy(OrchardBlockTags.WINTER_CROPS, WINTER_CROPS);
            copy(OrchardBlockTags.YEAR_ROUND_CROPS, YEAR_ROUND_CROPS);

            fruitsAndFoods("banana", OrchardItems.BANANA.get());
            fruitsAndFoods("cherry", OrchardItems.CHERRY.get());
            fruitsAndFoods("dragon_fruit", OrchardItems.DRAGON_FRUIT.get());
            fruitsAndFoods("lemon", OrchardItems.LEMON.get());
            fruitsAndFoods("lychee", OrchardItems.LYCHEE.get());
            fruitsAndFoods("mango", OrchardItems.MANGO.get());
            fruitsAndFoods("orange", OrchardItems.ORANGE.get());
            fruitsAndFoods("passion_fruit", OrchardItems.PASSION_FRUIT.get());
            fruitsAndFoods("pawpaw", OrchardItems.PAWPAW.get());
            fruitsAndFoods("peach", OrchardItems.PEACH.get());
            fruitsAndFoods("plum", OrchardItems.PLUM.get());
            fruitsAndFoods("starfruit", OrchardItems.STARFRUIT.get());

            fruitsAndFoods("citrus", OrchardItems.LEMON.get(), OrchardItems.ORANGE.get());
            tag(foodsTag("cinnamon")).add(OrchardItems.CINNAMON.get());
            tag(foodsTag("hazelnut")).add(OrchardItems.HAZELNUT.get());

            tag(Tags.Items.FOODS_FRUIT).add(
                    OrchardItems.BANANA.get(),
                    OrchardItems.CHERRY.get(),
                    OrchardItems.DRAGON_FRUIT.get(),
                    OrchardItems.LEMON.get(),
                    OrchardItems.LYCHEE.get(),
                    OrchardItems.MANGO.get(),
                    OrchardItems.ORANGE.get(),
                    OrchardItems.PASSION_FRUIT.get(),
                    OrchardItems.PAWPAW.get(),
                    OrchardItems.PEACH.get(),
                    OrchardItems.PLUM.get(),
                    OrchardItems.STARFRUIT.get()
            );
        }

        private static TagKey<Item> fruitsTag(String name) {
            return ItemTags.create(Tags.Items.FOODS_FRUIT.location().withSuffix("s/" + name));
        }

        private static TagKey<Item> foodsTag(String name) {
            return ItemTags.create(Tags.Items.FOODS.location().withSuffix("/" + name));
        }

        private void fruitsAndFoods(String name, Item... item) {
            tag(fruitsTag(name)).add(item);
            tag(foodsTag(name)).add(item);
        }
    }
}
