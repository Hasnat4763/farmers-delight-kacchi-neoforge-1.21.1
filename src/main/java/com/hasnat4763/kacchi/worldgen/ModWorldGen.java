package com.hasnat4763.kacchi.worldgen;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModWorldGen {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(
                    Registries.CONFIGURED_FEATURE,
                    ModFeatures::bootstrapConfigured
            )
            .add(
                    Registries.PLACED_FEATURE,
                    ModFeatures::bootstrapPlaced
            )
            .add(
                    NeoForgeRegistries.Keys.BIOME_MODIFIERS,
                    ModBiomeModifier::bootstrap
            );
}
