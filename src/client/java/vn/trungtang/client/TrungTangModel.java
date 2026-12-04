package vn.trungtang.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Standalone ordinary Trùng Tang model: retains its original 64x64 texture UVs. */
public final class TrungTangModel extends EntityModel<HorrorRenderState> {
    private final ModelPart head, leftArm, rightArm, leftLeg, rightLeg;

    public TrungTangModel(ModelPart root) {
        super(root);
        head = root.getChild("head");
        leftArm = root.getChild("left_arm");
        rightArm = root.getChild("right_arm");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-5, -10, -5, 10, 10, 10), PartPose.ZERO);
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 22)
                .addBox(-5, 0, -3, 10, 15, 6), PartPose.ZERO);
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
        head.xRot = state.xRot * Mth.DEG_TO_RAD;
        head.yRot = state.yRot * Mth.DEG_TO_RAD;
        float move = state.walkAnimationPos * 0.42f;
        float sway = 0.80f * state.walkAnimationSpeed;
        leftLeg.xRot = Mth.cos(move) * sway;
        rightLeg.xRot = Mth.cos(move + Mth.PI) * sway;
        leftArm.xRot = -0.36f + Mth.cos(move + Mth.PI) * sway * 0.50f;
        rightArm.xRot = -0.36f + Mth.cos(move) * sway * 0.50f;
    }
}
