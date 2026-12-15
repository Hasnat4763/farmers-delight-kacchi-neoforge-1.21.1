package com.hasnat4763.kacchi.worldgen;

import com.hasnat4763.kacchi.entity.ModEntities;
import com.hasnat4763.kacchi.kacchi;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

public class ModBiomeModifier {
    public static final ResourceKey<BiomeModifier> SPAWN_HILSA = registerKey("spawn_hilsa");
    public static final ResourceKey<BiomeModifier> ADD_CHAI_CROP = registerKey("add_chai_crop");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {

        var biomes = context.lookup(Registries.BIOME);

        context.register(SPAWN_HILSA, new BiomeModifiers.AddSpawnsBiomeModifier(
                HolderSet.direct(
                        biomes.getOrThrow(Biomes.OCEAN),
                        biomes.getOrThrow(Biomes.LUKEWARM_OCEAN),
                        biomes.getOrThrow(Biomes.WARM_OCEAN),
                        biomes.getOrThrow(Biomes.RIVER),
                        biomes.getOrThrow(Biomes.MANGROVE_SWAMP)
                ),
                List.of(
                        new MobSpawnSettings.SpawnerData(ModEntities.HILSA.get(),
                                50, 10, 20))));

        // Tea grows wild in hot, humid, heavily forested hills (Assam, Sylhet, Yunnan):
        // the jungle biomes are Minecraft's closest analogue.
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        context.register(ADD_CHAI_CROP, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(
                        biomes.getOrThrow(Biomes.JUNGLE),
                        biomes.getOrThrow(Biomes.SPARSE_JUNGLE),
                        biomes.getOrThrow(Biomes.BAMBOO_JUNGLE)
                ),
                HolderSet.direct(placedFeatures.getOrThrow(ModFeatures.PATCH_CHAI_CROP)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(kacchi.MODID, name));
    }
}