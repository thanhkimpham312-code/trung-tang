package vn.trungtang;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;

/** 3 damage vs ordinary mobs, 10 vs Trùng Tang; boss Thần Trùng is weapon-immune. */
public final class KiemTruTaItem extends Item {
    public KiemTruTaItem(Properties properties) { super(properties); }

    @Override
    public float getAttackDamageBonus(Entity target, float baseAttackDamage, DamageSource source) {
        if (target instanceof HorrorMob horror && horror.isTrungTang()) return 7.0f;
        return 0.0f;
    }
}
