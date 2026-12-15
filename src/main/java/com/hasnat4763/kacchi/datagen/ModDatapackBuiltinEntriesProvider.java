package com.hasnat4763.kacchi.datagen;

import com.hasnat4763.kacchi.kacchi;
import com.hasnat4763.kacchi.worldgen.ModWorldGen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModDatapackBuiltinEntriesProvider
        extends DatapackBuiltinEntriesProvider {

    public ModDatapackBuiltinEntriesProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(
                output,
                registries,
                ModWorldGen.BUILDER,
                Set.of(kacchi.MODID)
        );
    }
}