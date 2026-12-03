package vn.trungtang;

import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;

import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemLore;

/** Ben trong vu khi co dau Huyet Cau; khong phai enchant vanilla. */
public final class BloodWeapon {
    private static final String TAG = "trungtang_huyet_cau";
    private BloodWeapon() {}

    public static boolean isWeapon(ItemStack stack) {
        return !stack.isEmpty()
                && (stack.is(ItemTags.SWORDS) || stack.is(ItemTags.AXES)
                    || stack.is(Items.TRIDENT) || stack.is(Items.MACE));
    }

    public static boolean isCoated(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().contains(TAG);
    }

    public static ItemStack infuse(ItemStack original) {
        ItemStack result = original.copy();
        CustomData.update(DataComponents.CUSTOM_DATA, result, tag -> tag.putBoolean(TAG, true));
        result.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        result.set(DataComponents.LORE, new ItemLore(List.of(
                Component.literal("§cHuyết Cẩu: +50% sát thương tà ma"))));
        return result;
    }
}
