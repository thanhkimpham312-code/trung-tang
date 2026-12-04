package vn.trungtang;

import java.util.function.Function;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;

public class ModItems {
    public static final Item BUA_TRAN_TRUNG = item("bua_tran_trung", BuaTranTrungItem::new);
    public static final Item HUYET_CAU = item("huyet_cau", Item::new);
    private static final ToolMaterial EXORCIST_WOOD = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL, 360, 2.0f, 0.0f, 15, ItemTags.PLANKS);
    public static final Item KIEM_TRU_TA = item("kiem_tru_ta", KiemTruTaItem::new,
            new Item.Properties().sword(EXORCIST_WOOD, 2.0f, -2.3f));
    public static final Item THAN_TRUNG_EGG = item("than_trung_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.THAN_TRUNG));

    private static Item item(String name, Function<Item.Properties, Item> factory) {
        return item(name, factory, new Item.Properties());
    }

    private static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> { entries.accept(BUA_TRAN_TRUNG); entries.accept(HUYET_CAU); entries.accept(KIEM_TRU_TA); });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(THAN_TRUNG_EGG);
        });
    }
}
