package vn.trungtang.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Humanoid Trung Tang; Than Trung la quy nhan dau chim, mo do va canh den. */
public class HorrorModel extends EntityModel<HorrorRenderState> {
    private final ModelPart humanHead, birdHead, leftWing, rightWing;
    private final ModelPart leftArm, rightArm, leftLeg, rightLeg;

    public HorrorModel(ModelPart root) {
        super(root);
        humanHead = root.getChild("head");
        birdHead = root.getChild("bird_head");
        leftWing = root.getChild("left_wing");
        rightWing = root.getChild("right_wing");
        leftArm = root.getChild("left_arm");
        rightArm = root.getChild("right_arm");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-5, -10, -5, 10, 10, 10), PartPose.offset(0, 0, 0));

        PartDefinition birdHead = root.addOrReplaceChild("bird_head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4, -10, -4, 8, 9, 9),
                PartPose.offset(0, 0, 0));
        // Mo do nho ra phia truoc mat, silhouette nhan ra ngay ca khi chua nhin texture.
        birdHead.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(0, 45)
                .addBox(-2, -6, -12, 4, 3, 9), PartPose.ZERO);
        birdHead.addOrReplaceChild("crest", CubeListBuilder.create().texOffs(38, 0)
                .addBox(-1, -14, -1, 2, 5, 3), PartPose.ZERO);

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 22)
                .addBox(-5, 0, -3, 10, 15, 6), PartPose.offset(0, 0, 0));

        root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(33, 36)
                .addBox(0, 0, -1, 11, 14, 2), PartPose.offset(5, 3, 2));
        root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(33, 36)
                .addBox(-11, 0, -1, 11, 14, 2), PartPose.offset(-5, 3, 2));

        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 22)
                .addBox(-1, -2, -2, 4, 14, 4), PartPose.offset(6, 2, 0));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(32, 22)
                .addBox(-3, -2, -2, 4, 14, 4), PartPose.offset(-6, 2, 0));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(48, 22)
                .addBox(-2, 0, -2, 4, 11, 4), PartPose.offset(2.3f, 14, 0));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(48, 22)
                .addBox(-2, 0, -2, 4, 11, 4), PartPose.offset(-2.3f, 14, 0));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override public void setupAnim(HorrorRenderState state) {
        super.setupAnim(state);
        humanHead.visible = state.trungTang;
        birdHead.visible = !state.trungTang;
        leftWing.visible = !state.trungTang;
        rightWing.visible = !state.trungTang;

        humanHead.xRot = birdHead.xRot = state.xRot * Mth.DEG_TO_RAD;
        humanHead.yRot = birdHead.yRot = state.yRot * Mth.DEG_TO_RAD;

        float move = state.walkAnimationPos * 0.42f;
        float sway = 0.80f * state.walkAnimationSpeed;
        leftLeg.xRot = Mth.cos(move) * sway;
        rightLeg.xRot = Mth.cos(move + Mth.PI) * sway;
        leftArm.xRot = -0.36f + Mth.cos(move + Mth.PI) * sway * 0.5f;
        rightArm.xRot = -0.36f + Mth.cos(move) * sway * 0.5f;

        // Dap canh cham va keo dai trong khi trieu hoi bong ma.
        float flap = Mth.cos(state.ageInTicks * 0.15f) * (state.omen ? 0.42f : 0.17f);
        leftWing.zRot = flap;
        rightWing.zRot = -flap;
    }
}
