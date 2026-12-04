package vn.trungtang;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;

/**
 * Wooden Exorcist Sword:
 * normal hit = 3 attack damage;
 * against Trùng Tang and Thần Trùng = 3 + 7 bonus = 10 on a fully charged hit.
 */
public final class KiemTruTaItem extends Item {
    public KiemTruTaItem(Properties properties) {
        super(properties);
    }

    @Override
    public float getAttackDamageBonus(Entity target, float baseAttackDamage, DamageSource source) {
        if (target instanceof HorrorMob horror && (horror.isTrungTang() || horror.isThanTrung())) {
            return 7.0f;
        }
        return 0.0f;
    }
}
