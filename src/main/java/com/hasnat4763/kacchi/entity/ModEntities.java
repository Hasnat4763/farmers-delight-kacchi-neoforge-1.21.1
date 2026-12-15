package com.hasnat4763.kacchi.entity;

import com.hasnat4763.kacchi.entity.Hilsa.HilsaEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.hasnat4763.kacchi.kacchi.MODID;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MODID);



    public static final Supplier<EntityType<HilsaEntity>> HILSA =
            ENTITY_TYPES.register("hilsa",
                    () -> EntityType.Builder
                            .of(HilsaEntity::new, MobCategory.WATER_AMBIENT)
                            .sized(0.5F, 0.3F)
                            .build("hilsa"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
