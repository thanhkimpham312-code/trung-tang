package vn.trungtang;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Huyết Cẩu can only turn a wooden sword into the dedicated Kiếm Trừ Tà item. */
public final class BloodWeapon {
    private BloodWeapon() {}
    public static boolean isWeapon(ItemStack stack) { return stack.is(Items.WOODEN_SWORD); }

    public static ItemStack infuse(ItemStack woodSword) {
        ItemStack result = new ItemStack(ModItems.KIEM_TRU_TA);
        // Carry over how worn the source wooden sword is (normalised to 360 durability).
        int oldMax = Math.max(1, woodSword.getMaxDamage());
        result.setDamageValue(Math.min(359,
                (int) Math.round((double) woodSword.getDamageValue() * 360 / oldMax)));
        return result;
    }
}
