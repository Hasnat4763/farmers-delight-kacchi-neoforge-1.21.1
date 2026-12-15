package com.hasnat4763.kacchi;

import com.hasnat4763.kacchi.client.model.HilsaModel;
import com.hasnat4763.kacchi.entity.Hilsa.HilsaRenderer;
import com.hasnat4763.kacchi.entity.ModEntities;
import com.hasnat4763.kacchi.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;
import net.neoforged.neoforge.client.IArmPoseTransformer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = kacchi.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = kacchi.MODID, value = Dist.CLIENT)
public class kacchiClient {
    // Vanilla 1.21.1 has no third-person arm pose for DRINK/EAT (PlayerRenderer.getArmPose
    // only handles BLOCK, BOW, SPYGLASS, etc.), so drinks only animate in first person.
    // This custom pose (injected into HumanoidModel.ArmPose via META-INF/enumextender.json)
    // raises the arm to the mouth with a slight sipping bob while drinking.
    public static final EnumProxy<HumanoidModel.ArmPose> DRINKING_PROXY = new EnumProxy<>(
            HumanoidModel.ArmPose.class,
            false,
            (IArmPoseTransformer) (model, entity, arm) -> {
                ModelPart armPart = arm == HumanoidArm.RIGHT ? model.rightArm : model.leftArm;
                float bob = Mth.sin(entity.getTicksUsingItem() * 0.55F) * 0.07F;
                armPart.xRot = -1.45F + bob;
                armPart.yRot = arm == HumanoidArm.RIGHT ? -0.45F : 0.45F;
                model.head.xRot -= 0.12F;
            });

    public kacchiClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        kacchi.LOGGER.info("HELLO FROM CLIENT SETUP");
        kacchi.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(
                ModEntities.HILSA.get(),
                HilsaRenderer::new
        );
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            @Override
            public HumanoidModel.ArmPose getArmPose(LivingEntity entity, InteractionHand hand, ItemStack stack) {
                return entity.isUsingItem() && entity.getUsedItemHand() == hand ? DRINKING_PROXY.getValue() : null;
            }
        }, ModItems.MILK_TEA.get());
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(
                HilsaModel.LAYER_LOCATION,
                HilsaModel::createBodyLayer
        );
    }
}
