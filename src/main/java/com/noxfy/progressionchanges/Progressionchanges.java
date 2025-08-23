package com.noxfy.progressionchanges;

import com.noxfy.progressionchanges.entity.TestEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class Progressionchanges implements ModInitializer {

    public static final String MOD_ID = "progressionchanges";

    public static final EntityType<TestEntity> TEST_ENTITY = registerEntity(MOD_ID,"test_entity",EntityType.Builder.create(TestEntity::new, SpawnGroup.MISC).dimensions(0.75f, 0.75f));

    public static <T extends Entity>EntityType<T> registerEntity(String namespace, String id, EntityType.Builder<T> type) {
        RegistryKey<EntityType<?>> registryKey = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(namespace, id));
        return Registry.register(Registries.ENTITY_TYPE, registryKey, type.build(registryKey));
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(
                TEST_ENTITY,
                // 3. Define the attributes you want your entity to have
                // This is the part that was likely missing
                LivingEntity.createLivingAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 20.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.25)
                        .add(EntityAttributes.ATTACK_DAMAGE, 5.0)
                        .add(EntityAttributes.FOLLOW_RANGE, 16.0)
        );
    }
}
