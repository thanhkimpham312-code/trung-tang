package vn.trungtang.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import vn.trungtang.ModEntities;
import vn.trungtang.TrungTangMod;

public class TrungTangClient implements ClientModInitializer {
    public static final ModelLayerLocation THAN_TRUNG_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, "than_trung"), "main");
    public static final ModelLayerLocation TRUNG_TANG_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, "trung_tang"), "main");

    @Override public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(THAN_TRUNG_LAYER, HorrorModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(TRUNG_TANG_LAYER, TrungTangModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.THAN_TRUNG, HorrorRenderer::new);
        EntityRendererRegistry.register(ModEntities.TRUNG_TANG, TrungTangRenderer::new);
        PhoneClockHud.register();
    }
}
