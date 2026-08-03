package com.hasnat4763.kacchi;

import com.hasnat4763.kacchi.entity.Hilsa.HilsaEntity;
import com.hasnat4763.kacchi.entity.ModEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;


public class ModEntityEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(
                ModEntities.HILSA.get(),
                HilsaEntity.createAttributes().build()
        );
    }
}