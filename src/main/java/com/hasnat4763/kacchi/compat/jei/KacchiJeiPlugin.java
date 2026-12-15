package com.hasnat4763.kacchi.compat.jei;

import com.hasnat4763.kacchi.block.ModBlocks;
import com.hasnat4763.kacchi.item.ModItems;
import com.hasnat4763.kacchi.kacchi;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

// Optional JEI integration: info pages for items whose source is not a normal
// recipe (villager trade, wild harvesting, fishing). Farmer's Delight recipes
// already appear in JEI through Farmer's Delight itself. Only loaded when JEI is present.
@JeiPlugin
public class KacchiJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(kacchi.MODID, "jei_plugin");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addIngredientInfo(
                new ItemStack(ModItems.MASALA.get()), VanillaTypes.ITEM_STACK,
                Component.translatable("jei.kacchi.masala.info"));
        registration.addIngredientInfo(
                new ItemStack(ModBlocks.CHAI_CROP.get().asItem()), VanillaTypes.ITEM_STACK,
                Component.translatable("jei.kacchi.chai_crop.info"));
        registration.addIngredientInfo(
                new ItemStack(ModItems.CHAI_SEEDS.get()), VanillaTypes.ITEM_STACK,
                Component.translatable("jei.kacchi.chai_seeds.info"));
        registration.addIngredientInfo(
                new ItemStack(ModItems.CHAI_LEAVES.get()), VanillaTypes.ITEM_STACK,
                Component.translatable("jei.kacchi.chai_leaves.info"));
        registration.addIngredientInfo(
                new ItemStack(ModItems.RAW_HILSA.get()), VanillaTypes.ITEM_STACK,
                Component.translatable("jei.kacchi.raw_hilsa.info"));
    }
}
