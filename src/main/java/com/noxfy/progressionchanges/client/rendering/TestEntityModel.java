package com.noxfy.progressionchanges.client.rendering;

import com.noxfy.progressionchanges.Progressionchanges;
import com.noxfy.progressionchanges.entity.TestEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelPartNames;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;


@Environment(EnvType.CLIENT)
public class TestEntityModel extends EntityModel<LivingEntityRenderState> {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(Identifier.of(Progressionchanges.MOD_ID, "test_entity_model"), "main");

    public TestEntityModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.right_arm = root.getChild("right_arm");
        this.left_arm = root.getChild("left_arm");
        this.right_leg = root.getChild("right_leg");
        this.left_leg = root.getChild("left_leg");
    }



    public static TexturedModelData getTexturedModelData() {
        var modelData = new ModelData();
        var modelPartData = modelData.getRoot();
        modelPartData.addChild("body",
                ModelPartBuilder.create().uv(0, 0)
                        .cuboid(-8.0F, -16.0F, -8.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F)).uv(32, 32)
                        .cuboid(-6.0F, -8.0F, -12.0F, 12.0F, 8.0F, 4.0F, new Dilation(0.0F)).uv(0, 32)
                        .cuboid(-6.0F, -12.0F, 8.0F, 12.0F, 12.0F, 4.0F, new Dilation(0.0F)).uv(32, 44)
                        .cuboid(-4.0F, -8.0F, 12.0F, 8.0F, 8.0F, 4.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, 24.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }
}

//package com.noxfy.progressionchanges.client.rendering;
//
//import com.noxfy.progressionchanges.Progressionchanges;
//import net.minecraft.client.model.*;
//        import net.minecraft.client.render.entity.model.EntityModel;
//import net.minecraft.client.render.entity.model.EntityModelLayer;
//import net.minecraft.client.render.entity.state.LivingEntityRenderState;
//import net.minecraft.entity.LivingEntity;
//import net.minecraft.util.Identifier;
//
//public class TestEntityModel extends EntityModel<LivingEntityRenderState> { // 👈 Change this to LivingEntity or your custom entity
//    // The model parts
//    private final ModelPart body;
//    private final ModelPart head;
//    private final ModelPart right_arm;
//    private final ModelPart left_arm;
//    private final ModelPart right_leg;
//    private final ModelPart left_leg;
//
//    // Use a proper identifier for the model layer
//    public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(Identifier.of(Progressionchanges.MOD_ID, "test_entity_model"), "main");
//
//    public TestEntityModel(ModelPart root) {
//        super(root);
//        // Constructor is correct
//        this.body = root.getChild("body");
//        this.head = root.getChild("head");
//        this.right_arm = root.getChild("right_arm");
//        this.left_arm = root.getChild("left_arm");
//        this.right_leg = root.getChild("right_leg");
//        this.left_leg = root.getChild("left_leg");
//    }
//
//    // This is the working, modern method from Blockbench. Replace your old one with this.
//    public static LayerDefinition createBodyLayer() {
//        MeshDefinition meshdefinition = new MeshDefinition();
//        PartDefinition partdefinition = meshdefinition.getRoot();
//
//        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 40).addBox(-9.0F, -2.0F, -6.0F, 18.0F, 12.0F, 11.0F, new CubeDeformation(0.0F))
//                .texOffs(0, 70).addBox(-4.5F, 10.0F, -3.0F, 9.0F, 5.0F, 6.0F, new CubeDeformation(0.5F)), PartPose.offset(0.0F, -7.0F, 0.0F));
//
//        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -12.0F, -5.5F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
//                .texOffs(24, 0).addBox(-1.0F, -5.0F, -7.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, -2.0F));
//
//        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(60, 21).addBox(-13.0F, -2.5F, -3.0F, 4.0F, 30.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));
//
//        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(60, 58).addBox(9.0F, -2.5F, -3.0F, 4.0F, 30.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));
//
//        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(37, 0).addBox(-3.5F, -3.0F, -3.0F, 6.0F, 16.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 11.0F, 0.0F));
//
//        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(60, 0).addBox(-3.5F, -3.0F, -3.0F, 6.0F, 16.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 11.0F, 0.0F));
//
//        return LayerDefinition.create(meshdefinition, 128, 128);
//    }
//
//    @Override
//    public void setAngles(LivingEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
//        // Animation logic goes here
//    }
//
//    @Override
//    public void render(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha) {
//        // You'll need to define a root part to render all children
//        body.render(matrices, vertices, light, overlay);
//        head.render(matrices, vertices, light, overlay);
//        right_arm.render(matrices, vertices, light, overlay);
//        left_arm.render(matrices, vertices, light, overlay);
//        right_leg.render(matrices, vertices, light, overlay);
//        left_leg.render(matrices, vertices, light, overlay);
//    }
//}
