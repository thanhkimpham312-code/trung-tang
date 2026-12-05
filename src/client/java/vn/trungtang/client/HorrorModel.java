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
        // Tay Minecraft kiểu player: mỗi tay chỉ gồm một khối 4x12x4.
        // Bỏ toàn bộ lòng bàn tay/móng vuốt phụ gây chồng hình và lỗi texture.
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(76, 0).addBox(-1, -2, -2, 4, 12, 4),
                PartPose.offset(6.4f, 2.5f, -1.4f));
        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(94, 0).addBox(-3, -2, -2, 4, 12, 4),
                PartPose.offset(-6.4f, 2.5f, -1.4f));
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
        // All four beak segments share ONE solid-red atlas swatch at (194,82).
        // The old tip UV (246,25) was DARKER than the base (230,25).
        // A dedicated red swatch avoids seams, transparent UVs and color drift.
        // Pointed RED BIRD BEAK: one continuous closed shape with 4
        // overlapping segments, tapering in both width and height.
        // Root connects INTO the face (front of head is Z=-5).
        // Lower placement keeps the beak below the white eyes.
        PartDefinition beak = birdHead.addOrReplaceChild("beak",
                CubeListBuilder.create().texOffs(194, 82)
                        .addBox(-1.7f, -3.8f, -7.1f, 3.4f, 2.4f, 2.9f),
                PartPose.ZERO);
        // Each next segment overlaps the previous one to avoid a hole.
        beak.addOrReplaceChild("beak_mid",
                CubeListBuilder.create().texOffs(194, 82)
                        .addBox(-1.15f, -3.55f, -8.25f, 2.3f, 1.85f, 1.55f),
                PartPose.ZERO);
        beak.addOrReplaceChild("beak_tip",
                CubeListBuilder.create().texOffs(194, 82)
                        .addBox(-0.68f, -3.3f, -9.25f, 1.36f, 1.35f, 1.35f),
                PartPose.ZERO);
        beak.addOrReplaceChild("beak_point",
                CubeListBuilder.create().texOffs(194, 82)
                        .addBox(-0.24f, -3.05f, -9.85f, 0.48f, 0.85f, 0.85f),
                PartPose.ZERO);
        root.addOrReplaceChild("collar", CubeListBuilder.create().texOffs(0, 42).addBox(-5.2f, -0.3f, -4.5f, 10, 3, 9), PartPose.ZERO);
        root.addOrReplaceChild("beard", CubeListBuilder.create().texOffs(40, 42).addBox(-3.5f, 1, -4.2f, 7, 5, 3), PartPose.ZERO);
        root.addOrReplaceChild("beard_tip", CubeListBuilder.create().texOffs(62, 42).addBox(-1.5f, 5.1f, -4.1f, 3, 3, 2), PartPose.ZERO);
        PartDefinition robePart = root.addOrReplaceChild("robe", CubeListBuilder.create().texOffs(74, 42).addBox(-4.5f, 2.8f, -3, 9, 16, 6), PartPose.ZERO);
        robePart.addOrReplaceChild("robe_detail", CubeListBuilder.create().texOffs(106, 42).addBox(-3.6f, 7.4f, -3.5f, 2, 10, 1), PartPose.ZERO);
        root.addOrReplaceChild("robe_hem", CubeListBuilder.create().texOffs(114, 42).addBox(-5, 17.4f, -3.3f, 10, 2, 7), PartPose.ZERO);
        // Dáng Thần Trùng cũ: giữ nguyên đầu chim, mắt, mỏ, mũ và áo.
        // Chỉ bổ sung đôi cánh có lông, xòe vừa đủ nhìn rõ từ trước và sau.
        PartDefinition wingL = root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(150, 42).addBox(0, 0, -1.5f, 8, 13, 3),
                PartPose.offset(5.8f, 2.1f, 3.7f));
        PartDefinition wingR = root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(166, 42).addBox(-8, 0, -1.5f, 8, 13, 3),
                PartPose.offset(-5.8f, 2.1f, 3.7f));
        wingL.addOrReplaceChild("left_wing_tip",
                CubeListBuilder.create().texOffs(182, 42).addBox(4, 10.5f, -1.1f, 4, 5, 2),
                PartPose.ZERO);
        wingR.addOrReplaceChild("right_wing_tip",
                CubeListBuilder.create().texOffs(194, 42).addBox(-8, 10.5f, -1.1f, 4, 5, 2),
                PartPose.ZERO);
        wingL.addOrReplaceChild("left_feather",
                CubeListBuilder.create().texOffs(206, 42).addBox(1, 10.5f, -1.5f, 3, 6, 2),
                PartPose.ZERO);
        wingR.addOrReplaceChild("right_feather",
                CubeListBuilder.create().texOffs(216, 42).addBox(-4, 10.5f, -1.5f, 3, 6, 2),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override public void setupAnim(HorrorRenderState state) {
        super.setupAnim(state);
        boolean bird = !state.trungTang;
        humanHead.visible = body.visible = !bird;
        // Separate movable arms always remain visible on the bird boss.
        leftArm.visible = rightArm.visible = true;
        birdHead.visible = robe.visible = collar.visible = beard.visible = beardTip.visible = robeHem.visible = bird;
        leftWing.visible = rightWing.visible = bird;
        humanHead.xRot = birdHead.xRot = state.xRot * Mth.DEG_TO_RAD;
        humanHead.yRot = birdHead.yRot = state.yRot * Mth.DEG_TO_RAD;
        float walk = state.walkAnimationPos * 0.42f;
        float sway = 0.80f * state.walkAnimationSpeed;
        leftLeg.xRot = Mth.cos(walk) * sway;
        rightLeg.xRot = Mth.cos(walk + Mth.PI) * sway;
        // Arms hang forward and swing separately during walking or attacking.
        leftArm.xRot = -0.30f + Mth.cos(walk + Mth.PI) * sway * 0.45f;
        rightArm.xRot = -0.30f + Mth.cos(walk) * sway * 0.45f;
        leftArm.zRot = -0.08f;
        rightArm.zRot = 0.08f;
        leftArm.yRot = rightArm.yRot = 0.0f;

        // Wings are rooted BEHIND the shoulders and flap independently.
        float flap = Mth.cos(state.ageInTicks * 0.17f) * 0.12f;
        leftWing.zRot = -0.24f + flap;
        rightWing.zRot = 0.24f - flap;
        leftWing.yRot = -0.12f;
        rightWing.yRot = 0.12f;
        leftWing.xRot = rightWing.xRot = 0.03f;
    }
}
