package vn.trungtang;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class HorrorMob extends Monster {
    public HorrorMob(EntityType<? extends HorrorMob> type, Level level) {
        super(type, level);
    }

    public boolean isTrungTang() { return getType() == ModEntities.TRUNG_TANG; }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 34.0)
                .add(Attributes.ATTACK_DAMAGE, 5.0)
                .add(Attributes.MOVEMENT_SPEED, 0.29)
                .add(Attributes.FOLLOW_RANGE, 28.0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15, true));
        goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.70));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide() && tickCount % 60 == 0 && getTarget() instanceof Player player) {
            if (distanceToSqr(player) < (isTrungTang() ? 64.0 : 36.0)) {
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, isTrungTang() ? 90 : 45, 0));
                if (isTrungTang()) player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));
            }
        }
    }
}
