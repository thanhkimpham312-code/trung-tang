package vn.trungtang.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vn.trungtang.BloodWeapon;
import vn.trungtang.ModItems;

/**
 * De: vu khi o slot 1, Huyet Cau o slot 2; ton 3 cap kinh nghiem.
 * Mixin tai duoi createResult de khong can thay the logic vanilla.
 */
@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    @Shadow @Final private DataSlot cost;

    @Inject(method = "createResult", at = @At("TAIL"))
    private void trungtang$applyBlood(CallbackInfo ci) {
        AnvilMenu menu = (AnvilMenu) (Object) this;
        ItemStack weapon = menu.getSlot(0).getItem();
        ItemStack blood = menu.getSlot(1).getItem();
        if (!BloodWeapon.isWeapon(weapon) || !blood.is(ModItems.HUYET_CAU)
                || BloodWeapon.isCoated(weapon)) return;

        menu.getSlot(2).set(BloodWeapon.infuse(weapon));
        cost.set(3);
        menu.broadcastChanges();
    }
}
