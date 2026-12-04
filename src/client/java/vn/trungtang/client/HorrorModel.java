package vn.trungtang.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Fully rebuilt bird-headed Thần Trùng: crest, hooked red beak, feathered wings, tail and talons. */
public final class HorrorModel extends EntityModel<HorrorRenderState> {
    private final ModelPart humanHead, birdHead, leftWing, rightWing, tail;
    private final ModelPart leftArm, rightArm, leftLeg, rightLeg;

    public HorrorModel(ModelPart root) {
        super(root);
        humanHead = root.getChild("human_head");
        birdHead = root.getChild("bird_head");
        leftWing = root.getChild("left_wing");
        rightWing = root.getChild("right_wing");
        tail = root.getChild("tail");
        leftArm = root.getChild("left_arm");
        rightArm = root.getChild("right_arm");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("human_head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, -10, -5, 10, 10, 10),
                PartPose.ZERO);

        PartDefinition head = root.addOrReplaceChild("bird_head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, -10, -5, 10, 10, 10),
                PartPose.ZERO);
        // Longer beak protrudes forward; hook points down at the tip.
        head.addOrReplaceChild("beak",
                CubeListBuilder.create().texOffs(0, 50).addBox(-2.5f, -6, -12.0f, 5, 3, 8),
                PartPose.ZERO);
        head.addOrReplaceChild("beak_hook",
                CubeListBuilder.create().texOffs(38, 70).addBox(-1.5f, -3.0f, -12, 3, 4, 3),
                PartPose.ZERO);
        head.addOrReplaceChild("crest",
                CubeListBuilder.create().texOffs(50, 0).addBox(-2, -15, -1.5f, 4, 6, 4),
                PartPose.ZERO);
        head.addOrReplaceChild("left_horn",
                CubeListBuilder.create().texOffs(75, 0).addBox(3, -13, -1, 2, 5, 2),
                PartPose.ZERO);
        head.addOrReplaceChild("right_horn",
                CubeListBuilder.create().texOffs(75, 0).addBox(-5, -13, -1, 2, 5, 2),
                PartPose.ZERO);

        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 27).addBox(-5, 0, -3, 10, 15, 6),
                PartPose.ZERO);
        root.addOrReplaceChild("mantle",
                CubeListBuilder.create().texOffs(62, 80).addBox(-6, 0, 2.5f, 12, 14, 2),
                PartPose.ZERO);

        PartDefinition wingL = root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(38, 22).addBox(0, 0, -1, 12, 15, 2),
                PartPose.offset(5.0f, 2.0f, 2.0f));
        wingL.addOrReplaceChild("feather_a",
                CubeListBuilder.create().texOffs(85, 20).addBox(7, 6, -0.5f, 3, 14, 1),
                PartPose.ZERO);
        wingL.addOrReplaceChild("feather_b",
                CubeListBuilder.create().texOffs(96, 20).addBox(10, 5, -0.5f, 3, 12, 1),
                PartPose.ZERO);
        wingL.addOrReplaceChild("feather_c",
                CubeListBuilder.create().texOffs(108, 20).addBox(12, 3, -0.5f, 3, 10, 1),
                PartPose.ZERO);

        PartDefinition wingR = root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(38, 22).addBox(-12, 0, -1, 12, 15, 2),
                PartPose.offset(-5.0f, 2.0f, 2.0f));
        wingR.addOrReplaceChild("feather_a",
                CubeListBuilder.create().texOffs(85, 20).addBox(-10, 6, -0.5f, 3, 14, 1),
                PartPose.ZERO);
        wingR.addOrReplaceChild("feather_b",
                CubeListBuilder.create().texOffs(96, 20).addBox(-13, 5, -0.5f, 3, 12, 1),
                PartPose.ZERO);
        wingR.addOrReplaceChild("feather_c",
                CubeListBuilder.create().texOffs(108, 20).addBox(-15, 3, -0.5f, 3, 10, 1),
                PartPose.ZERO);

        PartDefinition tail = root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(90, 54).addBox(-2, 8, 2, 4, 12, 4),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail_feather_left",
                CubeListBuilder.create().texOffs(110, 54).addBox(1, 11, 3, 2, 12, 3),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail_feather_right",
                CubeListBuilder.create().texOffs(110, 54).addBox(-3, 11, 3, 2, 12, 3),
                PartPose.ZERO);

        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(0, 75).addBox(-1, -2, -2, 4, 14, 4),
                PartPose.offset(6, 2, 0));
        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(0, 75).addBox(-3, -2, -2, 4, 14, 4),
                PartPose.offset(-6, 2, 0));
        PartDefinition legL = root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(40, 58).addBox(-2, 0, -2, 4, 11, 4),
                PartPose.offset(2.4f, 14, 0));
        legL.addOrReplaceChild("talon",
                CubeListBuilder.create().texOffs(65, 59).addBox(-2, 10, -5, 4, 2, 5),
                PartPose.ZERO);
        PartDefinition legR = root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(40, 58).addBox(-2, 0, -2, 4, 11, 4),
                PartPose.offset(-2.4f, 14, 0));
        legR.addOrReplaceChild("talon",
                CubeListBuilder.create().texOffs(65, 59).addBox(-2, 10, -5, 4, 2, 5),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(HorrorRenderState state) {
        super.setupAnim(state);
        humanHead.visible = state.trungTang;
        birdHead.visible = !state.trungTang;
        leftWing.visible = rightWing.visible = tail.visible = !state.trungTang;

        float pitch = state.xRot * Mth.DEG_TO_RAD;
        float yaw = state.yRot * Mth.DEG_TO_RAD;
        humanHead.xRot = birdHead.xRot = pitch;
        humanHead.yRot = birdHead.yRot = yaw;

        float cycle = state.walkAnimationPos * 0.42f;
        float sway = state.walkAnimationSpeed * 0.8f;
        leftLeg.xRot = Mth.cos(cycle) * sway;
        rightLeg.xRot = Mth.cos(cycle + Mth.PI) * sway;
        leftArm.xRot = -0.35f + Mth.cos(cycle + Mth.PI) * sway * 0.5f;
        rightArm.xRot = -0.35f + Mth.cos(cycle) * sway * 0.5f;

        float flap = Mth.cos(state.ageInTicks * 0.14f) * 0.22f;
        leftWing.zRot = flap - 0.10f;
        rightWing.zRot = -flap + 0.10f;
        tail.xRot = 0.12f + Mth.sin(state.ageInTicks * 0.09f) * 0.10f;
    }
}
