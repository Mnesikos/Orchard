package com.github.mnesikos.orchard.data;

import com.github.mnesikos.orchard.Orchard;
import com.github.mnesikos.orchard.block.OrchardBlocks;
import com.github.mnesikos.orchard.item.OrchardItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class OrchardRecipes extends RecipeProvider {
    public OrchardRecipes(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(pOutput, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        crateRecipes(consumer, OrchardItems.BANANA.get(), OrchardBlocks.BANANA_CRATE.get());
        crateRecipes(consumer, OrchardItems.CHERRY.get(), OrchardBlocks.CHERRY_CRATE.get());
        crateRecipes(consumer, OrchardItems.CINNAMON.get(), OrchardBlocks.CINNAMON_CRATE.get());
        crateRecipes(consumer, OrchardItems.DRAGON_FRUIT.get(), OrchardBlocks.DRAGON_FRUIT_CRATE.get());
        crateRecipes(consumer, OrchardItems.HAZELNUT.get(), OrchardBlocks.HAZELNUT_CRATE.get());
        crateRecipes(consumer, OrchardItems.LEMON.get(), OrchardBlocks.LEMON_CRATE.get());
        crateRecipes(consumer, OrchardItems.LYCHEE.get(), OrchardBlocks.LYCHEE_CRATE.get());
        crateRecipes(consumer, OrchardItems.MANGO.get(), OrchardBlocks.MANGO_CRATE.get());
        crateRecipes(consumer, OrchardItems.ORANGE.get(), OrchardBlocks.ORANGE_CRATE.get());
        crateRecipes(consumer, OrchardItems.PASSION_FRUIT.get(), OrchardBlocks.PASSION_FRUIT_CRATE.get());
        crateRecipes(consumer, OrchardItems.PAWPAW.get(), OrchardBlocks.PAWPAW_CRATE.get());
        crateRecipes(consumer, OrchardItems.PEACH.get(), OrchardBlocks.PEACH_CRATE.get());
        crateRecipes(consumer, OrchardItems.PLUM.get(), OrchardBlocks.PLUM_CRATE.get());
        crateRecipes(consumer, Items.APPLE, OrchardBlocks.RED_APPLE_CRATE.get());
        crateRecipes(consumer, OrchardItems.STARFRUIT.get(), OrchardBlocks.STARFRUIT_CRATE.get());

        saplingsFromFruit(consumer, OrchardBlocks.BANANA_SAPLING.get(), OrchardItems.BANANA.get());
        saplingsFromFruit(consumer, OrchardBlocks.CHERRY_SAPLING.get(), OrchardItems.CHERRY.get());
        saplingsFromFruit(consumer, OrchardBlocks.CINNAMON_SAPLING.get(), OrchardItems.CINNAMON.get());
        saplingsFromFruit(consumer, OrchardBlocks.DRAGON_FRUIT_SAPLING.get(), OrchardItems.DRAGON_FRUIT.get());
        saplingsFromFruit(consumer, OrchardBlocks.HAZELNUT_SAPLING.get(), OrchardItems.HAZELNUT.get());
        saplingsFromFruit(consumer, OrchardBlocks.LEMON_SAPLING.get(), OrchardItems.LEMON.get());
        saplingsFromFruit(consumer, OrchardBlocks.LYCHEE_SAPLING.get(), OrchardItems.LYCHEE.get());
        saplingsFromFruit(consumer, OrchardBlocks.MANGO_SAPLING.get(), OrchardItems.MANGO.get());
        saplingsFromFruit(consumer, OrchardBlocks.ORANGE_SAPLING.get(), OrchardItems.ORANGE.get());
        saplingsFromFruit(consumer, OrchardBlocks.PASSION_FRUIT_SAPLING.get(), OrchardItems.PASSION_FRUIT.get());
        saplingsFromFruit(consumer, OrchardBlocks.PAWPAW_SAPLING.get(), OrchardItems.PAWPAW.get());
        saplingsFromFruit(consumer, OrchardBlocks.PEACH_SAPLING.get(), OrchardItems.PEACH.get());
        saplingsFromFruit(consumer, OrchardBlocks.PLUM_SAPLING.get(), OrchardItems.PLUM.get());
        saplingsFromFruit(consumer, OrchardBlocks.RED_APPLE_SAPLING.get(), Items.APPLE);
        saplingsFromFruit(consumer, OrchardBlocks.STARFRUIT_SAPLING.get(), OrchardItems.STARFRUIT.get());

        sticksFromBlock(consumer, OrchardBlocks.CINNAMON_LOG.get());
        sticksFromBlock(consumer, OrchardBlocks.STRIPPED_CINNAMON_LOG.get());
        sticksFromBlock(consumer, OrchardBlocks.PASSION_FRUIT_STALK.get());

        ItemLike dragonFruitCactus = OrchardBlocks.DRAGON_FRUIT_CACTUS.get();
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(dragonFruitCactus), RecipeCategory.MISC, Items.GREEN_DYE, 1.0F, 200).unlockedBy(getHasName(dragonFruitCactus), has(dragonFruitCactus)).save(consumer, getSimpleModdedRecipeName(Items.GREEN_DYE));
    }

    protected static void crateRecipes(RecipeOutput consumer, ItemLike unpacked, ItemLike packed) {
        nineBlockStorageRecipes(consumer, RecipeCategory.MISC, unpacked, RecipeCategory.BUILDING_BLOCKS, packed, getSimpleModdedRecipeName(packed), null, getSimpleModdedRecipeName(unpacked), null);
    }

    protected static void saplingsFromFruit(RecipeOutput consumer, ItemLike sapling, ItemLike fruit) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, sapling).requires(fruit, 4).unlockedBy(getHasName(fruit), has(fruit)).save(consumer);
    }

    protected static void sticksFromBlock(RecipeOutput consumer, ItemLike block) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.STICK, 4).requires(block).unlockedBy(getHasName(block), has(block)).save(consumer, Orchard.MOD_ID + ":" + getConversionRecipeName(Items.STICK, block));
    }

    protected static String getSimpleModdedRecipeName(ItemLike itemLike) {
        return Orchard.MOD_ID + ":" + getSimpleRecipeName(itemLike);
    }
}
