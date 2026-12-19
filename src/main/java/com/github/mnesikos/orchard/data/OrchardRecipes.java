package com.github.mnesikos.orchard.data;

import com.github.mnesikos.orchard.Orchard;
import com.github.mnesikos.orchard.block.OrchardBlocks;
import com.github.mnesikos.orchard.item.OrchardItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class OrchardRecipes extends RecipeProvider {
    public OrchardRecipes(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(pOutput, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        crateRecipes(consumer, OrchardItems.BANANA, OrchardBlocks.BANANA_CRATE);
        crateRecipes(consumer, OrchardItems.CHERRY, OrchardBlocks.CHERRY_CRATE);
        crateRecipes(consumer, OrchardItems.CINNAMON, OrchardBlocks.CINNAMON_CRATE);
        crateRecipes(consumer, OrchardItems.DRAGON_FRUIT, OrchardBlocks.DRAGON_FRUIT_CRATE);
        crateRecipes(consumer, OrchardItems.HAZELNUT, OrchardBlocks.HAZELNUT_CRATE);
        crateRecipes(consumer, OrchardItems.LEMON, OrchardBlocks.LEMON_CRATE);
        crateRecipes(consumer, OrchardItems.LYCHEE, OrchardBlocks.LYCHEE_CRATE);
        crateRecipes(consumer, OrchardItems.MANGO, OrchardBlocks.MANGO_CRATE);
        crateRecipes(consumer, OrchardItems.ORANGE, OrchardBlocks.ORANGE_CRATE);
        crateRecipes(consumer, OrchardItems.PASSION_FRUIT, OrchardBlocks.PASSION_FRUIT_CRATE);
        crateRecipes(consumer, OrchardItems.PAWPAW, OrchardBlocks.PAWPAW_CRATE);
        crateRecipes(consumer, OrchardItems.PEACH, OrchardBlocks.PEACH_CRATE);
        crateRecipes(consumer, OrchardItems.PLUM, OrchardBlocks.PLUM_CRATE);
        crateRecipes(consumer, Items.APPLE, OrchardBlocks.RED_APPLE_CRATE);
        crateRecipes(consumer, OrchardItems.STARFRUIT, OrchardBlocks.STARFRUIT_CRATE);

        saplingsFromFruit(consumer, OrchardBlocks.BANANA_SAPLING, OrchardItems.BANANA);
        saplingsFromFruit(consumer, OrchardBlocks.CHERRY_SAPLING, OrchardItems.CHERRY);
        saplingsFromFruit(consumer, OrchardBlocks.CINNAMON_SAPLING, OrchardItems.CINNAMON);
        saplingsFromFruit(consumer, OrchardBlocks.DRAGON_FRUIT_SAPLING, OrchardItems.DRAGON_FRUIT);
        saplingsFromFruit(consumer, OrchardBlocks.HAZELNUT_SAPLING, OrchardItems.HAZELNUT);
        saplingsFromFruit(consumer, OrchardBlocks.LEMON_SAPLING, OrchardItems.LEMON);
        saplingsFromFruit(consumer, OrchardBlocks.LYCHEE_SAPLING, OrchardItems.LYCHEE);
        saplingsFromFruit(consumer, OrchardBlocks.MANGO_SAPLING, OrchardItems.MANGO);
        saplingsFromFruit(consumer, OrchardBlocks.ORANGE_SAPLING, OrchardItems.ORANGE);
        saplingsFromFruit(consumer, OrchardBlocks.PASSION_FRUIT_SAPLING, OrchardItems.PASSION_FRUIT);
        saplingsFromFruit(consumer, OrchardBlocks.PAWPAW_SAPLING, OrchardItems.PAWPAW);
        saplingsFromFruit(consumer, OrchardBlocks.PEACH_SAPLING, OrchardItems.PEACH);
        saplingsFromFruit(consumer, OrchardBlocks.PLUM_SAPLING, OrchardItems.PLUM);
        saplingsFromFruit(consumer, OrchardBlocks.RED_APPLE_SAPLING, Items.APPLE);
        saplingsFromFruit(consumer, OrchardBlocks.STARFRUIT_SAPLING, OrchardItems.STARFRUIT);

        sticksFromBlock(consumer, OrchardBlocks.CINNAMON_LOG);
        sticksFromBlock(consumer, OrchardBlocks.STRIPPED_CINNAMON_LOG);
        sticksFromBlock(consumer, OrchardBlocks.PASSION_FRUIT_STALK);

        ItemLike dragonFruitCactus = OrchardBlocks.DRAGON_FRUIT_CACTUS;
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(dragonFruitCactus), RecipeCategory.MISC, Items.GREEN_DYE, 1.0F, 200).unlockedBy(getHasName(dragonFruitCactus), has(dragonFruitCactus)).save(consumer, getSimpleModdedRecipeName(Items.GREEN_DYE));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.ENERGY_DRINK).requires(OrchardItems.PAWPAW).requires(Items.SUGAR).requires(Ingredient.of(PotionContents.createItemStack(Items.POTION, Potions.WATER))).unlockedBy(getHasName(OrchardItems.PAWPAW), has(OrchardItems.PAWPAW)).save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.WHITE_ENERGY_DRINK).requires(OrchardItems.STARFRUIT).requires(Items.SUGAR).requires(Ingredient.of(PotionContents.createItemStack(Items.POTION, Potions.WATER))).unlockedBy(getHasName(OrchardItems.STARFRUIT), has(OrchardItems.STARFRUIT)).save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.PINK_ENERGY_DRINK).requires(OrchardItems.DRAGON_FRUIT).requires(Items.SUGAR).requires(Ingredient.of(PotionContents.createItemStack(Items.POTION, Potions.WATER))).unlockedBy(getHasName(OrchardItems.DRAGON_FRUIT), has(OrchardItems.DRAGON_FRUIT)).save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.MANA_ENERGY_DRINK).requires(OrchardItems.LEMON).requires(Items.SUGAR).requires(Ingredient.of(PotionContents.createItemStack(Items.POTION, Potions.WATER))).unlockedBy(getHasName(OrchardItems.LEMON), has(OrchardItems.LEMON)).save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.HAZELNUT_ELLA).requires(OrchardItems.HAZELNUT).requires(Items.SUGAR).unlockedBy(getHasName(OrchardItems.HAZELNUT), has(OrchardItems.HAZELNUT)).save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.CHOCOLATE_DONUT).requires(OrchardItems.HAZELNUT).requires(Items.SUGAR).requires(Items.WHEAT, 2).unlockedBy(getHasName(OrchardItems.HAZELNUT), has(OrchardItems.HAZELNUT)).save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, OrchardItems.LEMON_BEIGNETS).requires(OrchardItems.LEMON).requires(Items.SUGAR).requires(Items.WHEAT, 2).unlockedBy(getHasName(OrchardItems.LEMON), has(OrchardItems.LEMON)).save(consumer);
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
