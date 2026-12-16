package com.github.mnesikos.orchard.data;

import com.github.mnesikos.orchard.block.OrchardBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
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
    }
}
