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
    private final ModelPart leftClaw, rightClaw, leftShoulderSpike, rightShoulderSpike;
    private final ModelPart chestSigil, backSpines;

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
        leftClaw = root.getChild("left_claw");
        rightClaw = root.getChild("right_claw");
        leftShoulderSpike = root.getChild("spike_left");
        rightShoulderSpike = root.getChild("spike_right");
        chestSigil = root.getChild("chest_sigil");
        backSpines = root.getChild("back_spines");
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
                CubeListBuilder.create().texOffs(75, 0).addBox(-5, -15, -1, 2, 7, 2),
                PartPose.ZERO);
        // Hooked mandible, backward tusks and deep-set red eyes make a predatory bird skull.
        head.addOrReplaceChild("mandible",
                CubeListBuilder.create().texOffs(34, 101).addBox(-2, -2.5f, -10, 4, 2, 7),
                PartPose.ZERO);
        head.addOrReplaceChild("left_fang",
                CubeListBuilder.create().texOffs(6, 110).addBox(2.5f, -4, -9, 1.5f, 5, 2),
                PartPose.ZERO);
        head.addOrReplaceChild("right_fang",
                CubeListBuilder.create().texOffs(6, 110).addBox(-4, -4, -9, 1.5f, 5, 2),
                PartPose.ZERO);
        head.addOrReplaceChild("left_eye",
                CubeListBuilder.create().texOffs(56, 106).addBox(1.7f, -7, -5.65f, 2.5f, 2, 1),
                PartPose.ZERO);
        head.addOrReplaceChild("right_eye",
                CubeListBuilder.create().texOffs(56, 106).addBox(-4.2f, -7, -5.65f, 2.5f, 2, 1),
                PartPose.ZERO);

        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 27).addBox(-5, 0, -3, 10, 15, 6),
                PartPose.ZERO);
        root.addOrReplaceChild("mantle",
                CubeListBuilder.create().texOffs(62, 80).addBox(-6, 0, 2.5f, 12, 14, 2),
                PartPose.ZERO);
        // Bony ceremonial armor, with crimson heart-sigil in the chest.
        root.addOrReplaceChild("chest_sigil",
                CubeListBuilder.create().texOffs(44, 113).addBox(-2, 4, -3.65f, 4, 5, 1.5f),
                PartPose.ZERO);
        root.addOrReplaceChild("spike_left",
                CubeListBuilder.create().texOffs(82, 98).addBox(3.5f, -5, -1.5f, 3, 9, 3),
                PartPose.offset(5.0f, 1.0f, 1.0f));
        root.addOrReplaceChild("spike_right",
                CubeListBuilder.create().texOffs(82, 98).addBox(-6.5f, -5, -1.5f, 3, 9, 3),
                PartPose.offset(-5.0f, 1.0f, 1.0f));
        PartDefinition spines = root.addOrReplaceChild("back_spines",
                CubeListBuilder.create().texOffs(94, 94).addBox(-1.0f, -4.0f, 3.5f, 2, 11, 4),
                PartPose.ZERO);
        spines.addOrReplaceChild("spine_lower",
                CubeListBuilder.create().texOffs(94, 94).addBox(-1.0f, 9.0f, 3.0f, 2, 7, 3),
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
        wingL.addOrReplaceChild("scythe_tip",
                CubeListBuilder.create().texOffs(110, 82).addBox(13, 1, -0.5f, 5, 3, 2),
                PartPose.ZERO);
        wingL.addOrReplaceChild("ragged_tail",
                CubeListBuilder.create().texOffs(58, 110).addBox(2, 13, 0, 8, 7, 1),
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
        wingR.addOrReplaceChild("scythe_tip",
                CubeListBuilder.create().texOffs(110, 82).addBox(-18, 1, -0.5f, 5, 3, 2),
                PartPose.ZERO);
        wingR.addOrReplaceChild("ragged_tail",
                CubeListBuilder.create().texOffs(58, 110).addBox(-10, 13, 0, 8, 7, 1),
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
        // Separate claw geometry so ordinary Trùng Tang mobs retain their original arms.
        PartDefinition clawL = root.addOrReplaceChild("left_claw",
                CubeListBuilder.create().texOffs(4, 96).addBox(0, 11, -2, 3, 4, 4),
                PartPose.offset(6, 2, 0));
        clawL.addOrReplaceChild("talon_a", CubeListBuilder.create().texOffs(16, 110)
                .addBox(0, 14, -4, 1, 6, 3), PartPose.ZERO);
        clawL.addOrReplaceChild("talon_b", CubeListBuilder.create().texOffs(16, 110)
                .addBox(2, 14, -4, 1, 6, 3), PartPose.ZERO);
        PartDefinition clawR = root.addOrReplaceChild("right_claw",
                CubeListBuilder.create().texOffs(4, 96).addBox(-3, 11, -2, 3, 4, 4),
                PartPose.offset(-6, 2, 0));
        clawR.addOrReplaceChild("talon_a", CubeListBuilder.create().texOffs(16, 110)
                .addBox(-3, 14, -4, 1, 6, 3), PartPose.ZERO);
        clawR.addOrReplaceChild("talon_b", CubeListBuilder.create().texOffs(16, 110)
                .addBox(-1, 14, -4, 1, 6, 3), PartPose.ZERO);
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
        leftClaw.visible = rightClaw.visible = !state.trungTang;
        leftShoulderSpike.visible = rightShoulderSpike.visible = !state.trungTang;
        chestSigil.visible = backSpines.visible = !state.trungTang;

        float pitch = state.xRot * Mth.DEG_TO_RAD;
        float yaw = state.yRot * Mth.DEG_TO_RAD;
        humanHead.xRot = pitch;
        birdHead.xRot = pitch - (state.trungTang ? 0f : 0.10f);
        humanHead.yRot = birdHead.yRot = yaw;

        float cycle = state.walkAnimationPos * 0.42f;
        float sway = state.walkAnimationSpeed * 0.8f;
        leftLeg.xRot = Mth.cos(cycle) * sway;
        rightLeg.xRot = Mth.cos(cycle + Mth.PI) * sway;
        leftArm.xRot = -0.60f + Mth.cos(cycle + Mth.PI) * sway * 0.5f;
        rightArm.xRot = -0.60f + Mth.cos(cycle) * sway * 0.5f;
        leftClaw.xRot = leftArm.xRot;
        rightClaw.xRot = rightArm.xRot;

        float flap = Mth.cos(state.ageInTicks * 0.15f) * 0.28f;
        // Wings held open in a threatening silhouette, sharpened tips tilted up.
        leftWing.zRot = -0.35f + flap;
        rightWing.zRot = 0.35f - flap;
        leftWing.yRot = -0.18f;
        rightWing.yRot = 0.18f;
        tail.xRot = 0.28f + Mth.sin(state.ageInTicks * 0.09f) * 0.13f;
        chestSigil.zRot = Mth.sin(state.ageInTicks * 0.13f) * 0.025f;
    }
}
