package com.hasnat4763.kacchi.entity.Hilsa;

import com.hasnat4763.kacchi.client.model.HilsaModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import static com.hasnat4763.kacchi.kacchi.MODID;

public class HilsaRenderer extends MobRenderer<HilsaEntity, HilsaModel<HilsaEntity>> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(MODID, "textures/entity/hilsa.png");

    public HilsaRenderer(EntityRendererProvider.Context context) {
        super(context, new HilsaModel<>(context.bakeLayer(HilsaModel.LAYER_LOCATION)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(HilsaEntity entity) {
        return TEXTURE;
    }
}