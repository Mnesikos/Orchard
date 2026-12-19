package com.github.mnesikos.orchard.data;

import com.github.mnesikos.orchard.Orchard;
import com.github.mnesikos.orchard.item.OrchardItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class OrchardItemModels extends ItemModelProvider {
    public OrchardItemModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Orchard.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(OrchardItems.BANANA.get());
        basicItem(OrchardItems.CHERRY.get());
        basicItem(OrchardItems.CINNAMON.get());
        basicItem(OrchardItems.DRAGON_FRUIT.get());
        basicItem(OrchardItems.HAZELNUT.get());
        basicItem(OrchardItems.LEMON.get());
        basicItem(OrchardItems.LYCHEE.get());
        basicItem(OrchardItems.MANGO.get());
        basicItem(OrchardItems.ORANGE.get());
        basicItem(OrchardItems.PASSION_FRUIT.get());
        basicItem(OrchardItems.PAWPAW.get());
        basicItem(OrchardItems.PEACH.get());
        basicItem(OrchardItems.PLUM.get());
        basicItem(OrchardItems.STARFRUIT.get());

        basicItem(OrchardItems.ENERGY_DRINK.get());
        basicItem(OrchardItems.WHITE_ENERGY_DRINK.get());
        basicItem(OrchardItems.PINK_ENERGY_DRINK.get());
        basicItem(OrchardItems.MANA_ENERGY_DRINK.get());
        basicItem(OrchardItems.HAZELNUT_ELLA.get());
        basicItem(OrchardItems.CHOCOLATE_DONUT.get());
        basicItem(OrchardItems.LEMON_BEIGNETS.get());
    }
}
