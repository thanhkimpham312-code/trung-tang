package vn.trungtang.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import vn.trungtang.HorrorMob;
import vn.trungtang.TrungTangMod;

/** Separate renderer prevents Thần Trùng UV changes from breaking Trùng Tang textures. */
public final class TrungTangRenderer
        extends MobRenderer<HorrorMob, HorrorRenderState, TrungTangModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            TrungTangMod.MOD_ID, "textures/entity/trung_tang.png");

    public TrungTangRenderer(EntityRendererProvider.Context context) {
        super(context, new TrungTangModel(context.bakeLayer(TrungTangClient.TRUNG_TANG_LAYER)), 0.48f);
    }

    @Override public HorrorRenderState createRenderState() {
        return new HorrorRenderState();
    }

    @Override public Identifier getTextureLocation(HorrorRenderState state) {
        return TEXTURE;
    }
}
