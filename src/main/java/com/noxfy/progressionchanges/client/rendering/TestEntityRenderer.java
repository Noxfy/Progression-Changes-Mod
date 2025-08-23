package com.noxfy.progressionchanges.client.rendering;

import com.noxfy.progressionchanges.Progressionchanges;
import com.noxfy.progressionchanges.entity.TestEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class TestEntityRenderer extends MobEntityRenderer<TestEntity, LivingEntityRenderState, TestEntityModel> {
    public TestEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new TestEntityModel(context.getPart(TestEntityModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return Identifier.of(Progressionchanges.MOD_ID, "textures/entities/test_entity.png");
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }
}
