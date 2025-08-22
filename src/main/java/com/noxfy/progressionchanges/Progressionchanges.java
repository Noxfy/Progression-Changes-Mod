package com.noxfy.progressionchanges;

import com.noxfy.progressionchanges.entity.TestEntity;
import net.fabricmc.api.ModInitializer;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class Progressionchanges implements ModInitializer {

    public static final String MOD_ID = "progressionchanges";

//    public static final EntityType<TestEntity> TEST_ENTITY =
//            registerEntity("test_entity", getBuilder(URSpawnGroup.UNDERGROUND_DRAGON.spawnGroup, MoleclawEntity::new, MoleclawEntity.defaultWidth, MoleclawEntity.defaultHeight));

    @Override
    public void onInitialize() {
    }

//    private static <T extends Entity> EntityType<T> registerEntity(String id, EntityType.Builder<T> builder) {
//        return Registry.register(Registries.ENTITY_TYPE, UselessReptile.id(id), builder.build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, UselessReptile.id(id))));
//    }
}
