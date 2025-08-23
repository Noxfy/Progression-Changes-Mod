package com.noxfy.progressionchanges.client;

import com.noxfy.progressionchanges.Progressionchanges;
import com.noxfy.progressionchanges.client.rendering.TestEntityModel;
import com.noxfy.progressionchanges.client.rendering.TestEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class ProgressionchangesClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(TestEntityModel.LAYER_LOCATION, TestEntityModel::getTexturedModelData);
        EntityRendererRegistry.register(Progressionchanges.TEST_ENTITY, TestEntityRenderer::new);
    }
}
