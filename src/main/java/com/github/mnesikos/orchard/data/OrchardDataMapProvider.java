package com.github.mnesikos.orchard.data;

import com.github.mnesikos.orchard.block.OrchardBlocks;
import com.github.mnesikos.orchard.item.OrchardItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Strippable;

import java.util.concurrent.CompletableFuture;

public class OrchardDataMapProvider extends DataMapProvider {
    public OrchardDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.STRIPPABLES).add(OrchardBlocks.CINNAMON_LOG.getDelegate(), new Strippable(OrchardBlocks.STRIPPED_CINNAMON_LOG.get()), false);

        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(OrchardBlocks.BANANA_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.CHERRY_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.CINNAMON_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.DRAGON_FRUIT_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.HAZELNUT_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.LEMON_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.LYCHEE_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.MANGO_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.ORANGE_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PASSION_FRUIT_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PAWPAW_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PEACH_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PLUM_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.RED_APPLE_SAPLING.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.STARFRUIT_SAPLING.getId(), new Compostable(0.3F), false)

                .add(OrchardBlocks.BANANA_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.CHERRY_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.DRAGON_FRUIT_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.HAZELNUT_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.LEMON_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.LYCHEE_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.MANGO_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.ORANGE_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PASSION_FRUIT_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PAWPAW_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PEACH_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.PLUM_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.RED_APPLE_BUD.getId(), new Compostable(0.3F), false)
                .add(OrchardBlocks.STARFRUIT_BUD.getId(), new Compostable(0.3F), false)

                .add(OrchardBlocks.DRAGON_FRUIT_CACTUS.getId(), new Compostable(0.5F), false)

                .add(OrchardItems.BANANA.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.CHERRY.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.CINNAMON.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.DRAGON_FRUIT.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.HAZELNUT.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.LEMON.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.LYCHEE.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.MANGO.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.ORANGE.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.PASSION_FRUIT.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.PAWPAW.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.PEACH.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.PLUM.getId(), new Compostable(0.65F), false)
                .add(OrchardItems.STARFRUIT.getId(), new Compostable(0.65F), false)

                .add(OrchardBlocks.BANANA_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.CHERRY_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.CINNAMON_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.DRAGON_FRUIT_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.HAZELNUT_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.LEMON_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.LYCHEE_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.MANGO_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.ORANGE_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.PASSION_FRUIT_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.PAWPAW_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.PEACH_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.PLUM_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.RED_APPLE_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardBlocks.STARFRUIT_CRATE.getId(), new Compostable(0.85F), false)
                .add(OrchardItems.CHOCOLATE_DONUT.getId(), new Compostable(0.85F), false)
                .add(OrchardItems.LEMON_BEIGNETS.getId(), new Compostable(0.85F), false)
        ;
    }
}
