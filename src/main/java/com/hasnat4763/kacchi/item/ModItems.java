package com.hasnat4763.kacchi.item;

import com.hasnat4763.kacchi.block.ModBlocks;
import com.hasnat4763.kacchi.kacchi;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import static com.hasnat4763.kacchi.entity.ModEntities.HILSA;
import static com.hasnat4763.kacchi.kacchi.LOGGER;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(kacchi.MODID);
    public static final DeferredItem<Item> KACCHI = ITEMS.register("kacchi",
            () -> new Item(new Item.Properties().stacksTo(64).food(ModFoods.KACCHI)));
    public static final DeferredItem<Item> MASALA = ITEMS.register("masala",
            () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> CHICKBIR = ITEMS.register("chickbir",
            () -> new Item(new Item.Properties().stacksTo(64).food(ModFoods.CHICKBIR)));
    public static final DeferredItem<Item> PANTAVAAT = ITEMS.register("pantavaat",
            () -> new Item(new Item.Properties().stacksTo(64).food(ModFoods.PANTAVAAT)));
    public static final DeferredItem<Item> MACHVAAT = ITEMS.register("machvaat",
            () -> new Item(new Item.Properties().stacksTo(64).food(ModFoods.MACHVAAT)));
    public static final DeferredItem<Item> CHOPPED_POTATO = ITEMS.register("chopped_potato",
            ()-> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> CHAI_SEEDS = ITEMS.register("chai_seeds",
            ()-> new ItemNameBlockItem(ModBlocks.CHAI_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> CHAI_LEAVES = ITEMS.register("chai_leaves",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CLAY_CUP = ITEMS.register("clay_cup",
            ()-> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> TEA_CUP = ITEMS.register("tea_cup",
            ()-> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> RAW_HILSA = ITEMS.register("raw_hilsa",
            ()-> new Item(new Item.Properties().stacksTo(64).food(Foods.COD)));
    public static final DeferredItem<Item> COOKED_HILSA = ITEMS.register("cooked_hilsa",
            ()-> new Item(new Item.Properties().stacksTo(64).food(Foods.COOKED_COD)));
    public static final DeferredItem<Item> MILK_TEA = ITEMS.register("milk_tea",
            ()-> new DrinkableItem(new Item.Properties().stacksTo(1).food(ModFoods.MILKTEA).craftRemainder(TEA_CUP.get())));
    public static final DeferredItem<Item> YOGURT = ITEMS.register("yogurt",
            ()-> new ConsumableItem(new Item.Properties().stacksTo(16).food(ModFoods.YOGURT).craftRemainder(Items.BOWL)));
    public static final DeferredItem<Item> HILSA_SPAWN_EGG = ITEMS.register("hilsa_spawn_egg",
            () -> new DeferredSpawnEggItem(HILSA, 0xD4D7DF, 0x3C4E5A, new Item.Properties().stacksTo(64)));
    public static void register(IEventBus eventbus) {
        LOGGER.info("Registering Items for " + kacchi.MODID);
        ITEMS.register(eventbus);

    }
}
