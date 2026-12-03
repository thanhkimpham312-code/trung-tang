package vn.trungtang.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import vn.trungtang.ModEntities;
import vn.trungtang.TrungTangMod;

public class TrungTangClient implements ClientModInitializer {
    public static final ModelLayerLocation HORROR_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, "horror_mob"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(HORROR_LAYER, HorrorModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.THAN_TRUNG, HorrorRenderer::new);
        EntityRendererRegistry.register(ModEntities.TRUNG_TANG, HorrorRenderer::new);
        PhoneClockHud.register();
    }
}
