package com.hasnat4763.kacchi.worldgen;

import com.hasnat4763.kacchi.block.ChaiCropBlock;
import com.hasnat4763.kacchi.block.ModBlocks;
import com.hasnat4763.kacchi.kacchi;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.HeightmapPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;

public class ModFeatures {
    // Wild tea patches: one patch roughly every 32 chunks, clumped like a tea garden plot.
    private static final int PATCH_RARITY_CHANCE = 32;
    private static final int PATCH_TRIES = 48;
    private static final int PATCH_XZ_SPREAD = 7;
    private static final int PATCH_Y_SPREAD = 3;

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_CHAI_CROP_CONFIGURED = configuredKey("patch_chai_crop");
    public static final ResourceKey<PlacedFeature> PATCH_CHAI_CROP = placedKey("patch_chai_crop");

    public static void bootstrapConfigured(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        // Natural tea bushes are mature shrubs, so generate them at max age (ready to harvest).
        var matureChaiCrop = ModBlocks.CHAI_CROP.get().defaultBlockState()
                .setValue(ChaiCropBlock.AGE, ChaiCropBlock.MAX_AGE);

        var placedChaiCrop = PlacementUtils.inlinePlaced(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(matureChaiCrop)),
                BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        BlockPredicate.matchesTag(new Vec3i(0, -1, 0), BlockTags.DIRT))));

        context.register(PATCH_CHAI_CROP_CONFIGURED, new ConfiguredFeature<>(
                Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(PATCH_TRIES, PATCH_XZ_SPREAD, PATCH_Y_SPREAD, placedChaiCrop)));
    }

    public static void bootstrapPlaced(BootstrapContext<PlacedFeature> context) {
        var configuredChaiCrop = context.lookup(Registries.CONFIGURED_FEATURE)
                .getOrThrow(PATCH_CHAI_CROP_CONFIGURED);

        context.register(PATCH_CHAI_CROP, new PlacedFeature(configuredChaiCrop, List.<PlacementModifier>of(
                RarityFilter.onAverageOnceEvery(PATCH_RARITY_CHANCE),
                InSquarePlacement.spread(),
                HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                BiomeFilter.biome())));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> configuredKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(kacchi.MODID, name));
    }

    private static ResourceKey<PlacedFeature> placedKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(kacchi.MODID, name));
    }
}
