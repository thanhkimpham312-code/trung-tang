package vn.trungtang.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import vn.trungtang.HorrorMob;
import vn.trungtang.TrungTangMod;

public class HorrorRenderer extends MobRenderer<HorrorMob, HorrorRenderState, HorrorModel> {
    private static final Identifier THAN_TRUNG_TEXTURE = Identifier.fromNamespaceAndPath(
            TrungTangMod.MOD_ID, "textures/entity/than_trung.png");
    private static final Identifier TRUNG_TANG_TEXTURE = Identifier.fromNamespaceAndPath(
            TrungTangMod.MOD_ID, "textures/entity/trung_tang.png");

    public HorrorRenderer(EntityRendererProvider.Context context) {
        super(context, new HorrorModel(context.bakeLayer(TrungTangClient.THAN_TRUNG_LAYER)), 0.48f);
    }

    @Override public HorrorRenderState createRenderState() { return new HorrorRenderState(); }

    @Override public void extractRenderState(HorrorMob mob, HorrorRenderState state, float progress) {
        super.extractRenderState(mob, state, progress);
        state.trungTang = mob.isTrungTang();
        state.omen = mob.isManifestation();
    }

    @Override public Identifier getTextureLocation(HorrorRenderState state) {
        return state.trungTang ? TRUNG_TANG_TEXTURE : THAN_TRUNG_TEXTURE;
    }

    @Override protected int getModelTint(HorrorRenderState state) {
        return state.omen ? 0x66C2E8FF : 0xFFFFFFFF;
    }

    @Override protected RenderType getRenderType(
            HorrorRenderState state, boolean showBody, boolean translucent, boolean outline) {
        if (state.omen) return RenderTypes.entityTranslucent(getTextureLocation(state));
        return super.getRenderType(state, showBody, translucent, outline);
    }

    @Override protected float getShadowRadius(HorrorRenderState state) {
        return state.omen ? 0.0f : super.getShadowRadius(state);
    }
}
