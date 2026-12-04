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
 * Wooden Sword + Huyết Cẩu -> Kiếm Trừ Tà, costing three experience levels.
 * Inject at HEAD because vanilla createResult can return early for unknown ingredients.
 */
@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    @Shadow @Final private DataSlot cost;
    @Shadow private int repairItemCountCost;

    @Inject(method = "createResult", at = @At("HEAD"), cancellable = true)
    private void trungtang$makeExorcistSword(CallbackInfo ci) {
        AnvilMenu menu = (AnvilMenu) (Object) this;
        ItemStack input = menu.getSlot(0).getItem();
        ItemStack blood = menu.getSlot(1).getItem();
        if (!BloodWeapon.isWeapon(input) || !blood.is(ModItems.HUYET_CAU)) return;

        menu.getSlot(2).set(BloodWeapon.infuse(input));
        this.cost.set(3);
        this.repairItemCountCost = 1;
        menu.broadcastChanges();
        ci.cancel();
    }
}
