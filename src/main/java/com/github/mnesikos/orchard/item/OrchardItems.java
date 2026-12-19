package com.github.mnesikos.orchard.item;

import com.github.mnesikos.orchard.Orchard;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OrchardItems {
    public static final DeferredRegister.Items REGISTRAR = DeferredRegister.createItems(Orchard.MOD_ID);
    public static final DeferredRegister.Items REGISTRAR_NO_TAB = DeferredRegister.createItems(Orchard.MOD_ID);

    public static final DeferredItem<Item> BANANA = REGISTRAR.register("banana", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> CHERRY = REGISTRAR.register("cherry", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> CINNAMON = REGISTRAR.register("cinnamon", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DRAGON_FRUIT = REGISTRAR.register("dragon_fruit", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HAZELNUT = REGISTRAR.register("hazelnut", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LEMON = REGISTRAR.register("lemon", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build())));
    public static final DeferredItem<Item> LYCHEE = REGISTRAR.register("lychee", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build())));
    public static final DeferredItem<Item> MANGO = REGISTRAR.register("mango", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> ORANGE = REGISTRAR.register("orange", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> PASSION_FRUIT = REGISTRAR.register("passion_fruit", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> PAWPAW = REGISTRAR.register("pawpaw", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> PEACH = REGISTRAR.register("peach", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> PLUM = REGISTRAR.register("plum", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));
    public static final DeferredItem<Item> STARFRUIT = REGISTRAR.register("starfruit", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build())));

    public static final DeferredItem<Item> ENERGY_DRINK = REGISTRAR.register("energy_drink", () -> new DrinkItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 4800, 2), 1.0F).build())));
    public static final DeferredItem<Item> WHITE_ENERGY_DRINK = REGISTRAR.register("white_energy_drink", () -> new DrinkItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 4800, 2), 1.0F).build())));
    public static final DeferredItem<Item> PINK_ENERGY_DRINK = REGISTRAR.register("pink_energy_drink", () -> new DrinkItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 4800, 2), 1.0F).build())));
    public static final DeferredItem<Item> MANA_ENERGY_DRINK = REGISTRAR.register("mana_energy_drink", () -> new DrinkItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 4800, 2), 1.0F).build())));
    public static final DeferredItem<Item> HAZELNUT_ELLA = REGISTRAR.register("hazelnut_ella", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build())));
    public static final DeferredItem<Item> CHOCOLATE_DONUT = REGISTRAR.register("chocolate_donut", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.2F).build())));
    public static final DeferredItem<Item> LEMON_BEIGNETS = REGISTRAR.register("lemon_beignets", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.2F).build())));
}
