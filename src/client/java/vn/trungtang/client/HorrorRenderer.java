package vn.trungtang.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import vn.trungtang.HorrorMob;
import vn.trungtang.TrungTangMod;

public class HorrorRenderer extends MobRenderer<HorrorMob, HorrorRenderState, HorrorModel> {
    private static final Identifier THAN_TRUNG_TEXTURE = Identifier.fromNamespaceAndPath(
            TrungTangMod.MOD_ID, "textures/entity/than_trung.png");
    private static final Identifier TRUNG_TANG_TEXTURE = Identifier.fromNamespaceAndPath(
            TrungTangMod.MOD_ID, "textures/entity/trung_tang.png");

    public HorrorRenderer(EntityRendererProvider.Context context) {
        super(context, new HorrorModel(context.bakeLayer(TrungTangClient.HORROR_LAYER)), 0.48f);
    }

    @Override public HorrorRenderState createRenderState() { return new HorrorRenderState(); }

    @Override public void extractRenderState(HorrorMob mob, HorrorRenderState state, float progress) {
        super.extractRenderState(mob, state, progress);
        state.trungTang = mob.isTrungTang();
    }

    @Override public Identifier getTextureLocation(HorrorRenderState state) {
        return state.trungTang ? TRUNG_TANG_TEXTURE : THAN_TRUNG_TEXTURE;
    }
}
