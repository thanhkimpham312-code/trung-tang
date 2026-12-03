package vn.trungtang;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<HorrorMob> THAN_TRUNG = register("than_trung", 0.75f, 2.45f);
    public static final EntityType<HorrorMob> TRUNG_TANG = register("trung_tang", 0.85f, 2.30f);

    private static EntityType<HorrorMob> register(String id, float width, float height) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, id));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
                EntityType.Builder.of(HorrorMob::new, MobCategory.MONSTER).sized(width, height).build(key));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(THAN_TRUNG, HorrorMob.createAttributes());
        FabricDefaultAttributeRegistry.register(TRUNG_TANG, HorrorMob.createTrungTangAttributes());
    }
}
