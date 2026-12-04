package vn.trungtang.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Bird-headed spirit based on the supplied reference: white eyes, red beak, cap and tunic. */
public final class HorrorModel extends EntityModel<HorrorRenderState> {
    private final ModelPart humanHead, body, leftArm, rightArm, leftLeg, rightLeg;
    private final ModelPart birdHead, robe, collar, beard, beardTip, robeHem, leftWing, rightWing;

    public HorrorModel(ModelPart root) {
        super(root);
        humanHead = root.getChild("human_head");
        body = root.getChild("body");
        leftArm = root.getChild("left_arm");
        rightArm = root.getChild("right_arm");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
        birdHead = root.getChild("bird_head");
        robe = root.getChild("robe");
        collar = root.getChild("collar");
        beard = root.getChild("beard");
        beardTip = root.getChild("beard_tip");
        robeHem = root.getChild("robe_hem");
        leftWing = root.getChild("left_wing");
        rightWing = root.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("human_head", CubeListBuilder.create().texOffs(0, 0).addBox(-5, -10, -5, 10, 10, 10), PartPose.ZERO);
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(42, 0).addBox(-5, 0, -3, 10, 15, 6), PartPose.ZERO);
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(76, 0).addBox(-1, -2, -2, 4, 14, 4), PartPose.offset(6, 2, 0));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(94, 0).addBox(-3, -2, -2, 4, 14, 4), PartPose.offset(-6, 2, 0));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(112, 0).addBox(-2, 0, -2, 4, 11, 4), PartPose.offset(2.4f, 14, 0));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(130, 0).addBox(-2, 0, -2, 4, 11, 4), PartPose.offset(-2.4f, 14, 0));
        PartDefinition birdHead = root.addOrReplaceChild("bird_head", CubeListBuilder.create().texOffs(148, 0).addBox(-5.5f, -11, -5, 11, 11, 10), PartPose.ZERO);
        birdHead.addOrReplaceChild("cap_dome", CubeListBuilder.create().texOffs(192, 0).addBox(-6.2f, -14, -5.8f, 12, 5, 11), PartPose.ZERO);
        birdHead.addOrReplaceChild("cap_crown", CubeListBuilder.create().texOffs(0, 25).addBox(-5.2f, -15, -4.8f, 10, 3, 10), PartPose.ZERO);
        birdHead.addOrReplaceChild("cap_band", CubeListBuilder.create().texOffs(42, 25).addBox(-6.25f, -9.8f, -5.9f, 12, 1, 11), PartPose.ZERO);
        birdHead.addOrReplaceChild("cap_band_red", CubeListBuilder.create().texOffs(90, 25).addBox(-6.25f, -8.9f, -5.9f, 12, 1, 11), PartPose.ZERO);
        birdHead.addOrReplaceChild("cap_band_lower", CubeListBuilder.create().texOffs(138, 25).addBox(-6.25f, -8.1f, -5.9f, 12, 1, 11), PartPose.ZERO);
        PartDefinition eyeSocketL = birdHead.addOrReplaceChild("eye_socket_l", CubeListBuilder.create().texOffs(186, 25).addBox(1.4f, -5.7f, -6.25f, 4, 2, 1), PartPose.ZERO);
        PartDefinition eyeSocketR = birdHead.addOrReplaceChild("eye_socket_r", CubeListBuilder.create().texOffs(198, 25).addBox(-5.4f, -5.7f, -6.25f, 4, 2, 1), PartPose.ZERO);
        eyeSocketL.addOrReplaceChild("eye_l", CubeListBuilder.create().texOffs(210, 25).addBox(1.9f, -5.2f, -6.85f, 3, 1, 1), PartPose.ZERO);
        eyeSocketR.addOrReplaceChild("eye_r", CubeListBuilder.create().texOffs(220, 25).addBox(-4.9f, -5.2f, -6.85f, 3, 1, 1), PartPose.ZERO);
        PartDefinition beak = birdHead.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(230, 25).addBox(-1.5f, -5.8f, -8.6f, 3, 4, 4), PartPose.ZERO);
        beak.addOrReplaceChild("beak_tip", CubeListBuilder.create().texOffs(246, 25).addBox(-1, -2.3f, -10.4f, 2, 2, 2), PartPose.ZERO);
        root.addOrReplaceChild("collar", CubeListBuilder.create().texOffs(0, 42).addBox(-5.2f, -0.3f, -4.5f, 10, 3, 9), PartPose.ZERO);
        root.addOrReplaceChild("beard", CubeListBuilder.create().texOffs(40, 42).addBox(-3.5f, 1, -4.2f, 7, 5, 3), PartPose.ZERO);
        root.addOrReplaceChild("beard_tip", CubeListBuilder.create().texOffs(62, 42).addBox(-1.5f, 5.1f, -4.1f, 3, 3, 2), PartPose.ZERO);
        PartDefinition robePart = root.addOrReplaceChild("robe", CubeListBuilder.create().texOffs(74, 42).addBox(-4.5f, 2.8f, -3, 9, 16, 6), PartPose.ZERO);
        robePart.addOrReplaceChild("robe_detail", CubeListBuilder.create().texOffs(106, 42).addBox(-3.6f, 7.4f, -3.5f, 2, 10, 1), PartPose.ZERO);
        root.addOrReplaceChild("robe_hem", CubeListBuilder.create().texOffs(114, 42).addBox(-5, 17.4f, -3.3f, 10, 2, 7), PartPose.ZERO);
        // A pair of broad, layered raven wings. Kept behind the red tunic
        // and made wider than the torso so the silhouette is unmistakable.
        PartDefinition wingL = root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(0, 76)
                        .addBox(0, -3, -1.6f, 11, 9, 3.2f),
                PartPose.offset(5.4f, 2.0f, 2.6f));
        PartDefinition wingR = root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(36, 76)
                        .addBox(-11, -3, -1.6f, 11, 9, 3.2f),
                PartPose.offset(-5.4f, 2.0f, 2.6f));
        // Visible crimson underwing details, set forward from the feathers.
        wingL.addOrReplaceChild("inner_plumage", CubeListBuilder.create().texOffs(72, 76)
                .addBox(1.0f, -0.5f, -1.98f, 8.6f, 5.5f, 0.65f), PartPose.ZERO);
        wingR.addOrReplaceChild("inner_plumage", CubeListBuilder.create().texOffs(98, 76)
                .addBox(-9.6f, -0.5f, -1.98f, 8.6f, 5.5f, 0.65f), PartPose.ZERO);
        // Four separate flight feathers with progressively shorter outer tips.
        wingL.addOrReplaceChild("feather_1", CubeListBuilder.create().texOffs(126, 76)
                .addBox(1.5f, 4, -1.5f, 3, 16, 2.6f), PartPose.ZERO);
        wingL.addOrReplaceChild("feather_2", CubeListBuilder.create().texOffs(142, 76)
                .addBox(4.5f, 2.5f, -1.5f, 3, 16, 2.6f), PartPose.ZERO);
        wingL.addOrReplaceChild("feather_3", CubeListBuilder.create().texOffs(158, 76)
                .addBox(7.1f, 1, -1.5f, 3, 14, 2.6f), PartPose.ZERO);
        wingL.addOrReplaceChild("feather_4", CubeListBuilder.create().texOffs(174, 76)
                .addBox(9.3f, -1, -1.5f, 3.5f, 10, 2.6f), PartPose.ZERO);
        wingR.addOrReplaceChild("feather_1", CubeListBuilder.create().texOffs(126, 76)
                .addBox(-4.5f, 4, -1.5f, 3, 16, 2.6f), PartPose.ZERO);
        wingR.addOrReplaceChild("feather_2", CubeListBuilder.create().texOffs(142, 76)
                .addBox(-7.5f, 2.5f, -1.5f, 3, 16, 2.6f), PartPose.ZERO);
        wingR.addOrReplaceChild("feather_3", CubeListBuilder.create().texOffs(158, 76)
                .addBox(-10.1f, 1, -1.5f, 3, 14, 2.6f), PartPose.ZERO);
        wingR.addOrReplaceChild("feather_4", CubeListBuilder.create().texOffs(174, 76)
                .addBox(-12.8f, -1, -1.5f, 3.5f, 10, 2.6f), PartPose.ZERO);
        // Sharpen the outside wing silhouettes, without fantasy horns or armor.
        wingL.addOrReplaceChild("wing_point", CubeListBuilder.create().texOffs(194, 76)
                .addBox(10, -4, -1.0f, 5, 3, 2), PartPose.ZERO);
        wingR.addOrReplaceChild("wing_point", CubeListBuilder.create().texOffs(194, 76)
                .addBox(-15, -4, -1.0f, 5, 3, 2), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override public void setupAnim(HorrorRenderState state) {
        super.setupAnim(state);
        boolean bird = !state.trungTang;
        humanHead.visible = body.visible = leftArm.visible = rightArm.visible = !bird;
        birdHead.visible = robe.visible = collar.visible = beard.visible = beardTip.visible = robeHem.visible = bird;
        leftWing.visible = rightWing.visible = bird;
        humanHead.xRot = birdHead.xRot = state.xRot * Mth.DEG_TO_RAD;
        humanHead.yRot = birdHead.yRot = state.yRot * Mth.DEG_TO_RAD;
        float walk = state.walkAnimationPos * 0.42f;
        float sway = 0.80f * state.walkAnimationSpeed;
        leftLeg.xRot = Mth.cos(walk) * sway;
        rightLeg.xRot = Mth.cos(walk + Mth.PI) * sway;
        leftArm.xRot = -0.4f + Mth.cos(walk + Mth.PI) * sway * 0.5f;
        rightArm.xRot = -0.4f + Mth.cos(walk) * sway * 0.5f;
        // Wings open and breathe with a slow, eerie idle flap.
        float flap = Mth.cos(state.ageInTicks * 0.13f) * 0.13f;
        leftWing.zRot = -0.32f + flap;
        rightWing.zRot = 0.32f - flap;
        leftWing.yRot = -0.18f;
        rightWing.yRot = 0.18f;
        leftWing.xRot = Mth.sin(state.ageInTicks * 0.08f) * 0.06f;
        rightWing.xRot = Mth.sin(state.ageInTicks * 0.08f) * 0.06f;
    }
}
