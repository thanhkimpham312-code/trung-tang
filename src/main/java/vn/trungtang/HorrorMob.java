package vn.trungtang;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HorrorMob extends Monster {
    private static final EntityDataAccessor<Boolean> OMEN =
            SynchedEntityData.defineId(HorrorMob.class, EntityDataSerializers.BOOLEAN);
    private int omenTicks;

    public HorrorMob(EntityType<? extends HorrorMob> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(OMEN, false);
    }

    public boolean isTrungTang() { return getType() == ModEntities.TRUNG_TANG; }
    public boolean isThanTrung() { return getType() == ModEntities.THAN_TRUNG; }
    public boolean isManifestation() { return entityData.get(OMEN); }

    public void setManifestation(int ticks) {
        this.omenTicks = ticks;
        entityData.set(OMEN, true);
        setNoAi(true);
        setSilent(true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 250.0)
                .add(Attributes.ATTACK_DAMAGE, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.FOLLOW_RANGE, 64.0);
    }

    public static AttributeSupplier.Builder createTrungTangAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 34.0)
                .add(Attributes.ATTACK_DAMAGE, 5.0)
                .add(Attributes.MOVEMENT_SPEED, 0.29)
                .add(Attributes.FOLLOW_RANGE, 28.0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.70));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide() && isManifestation() && --omenTicks <= 0) discard();
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        if (isManifestation()) return false;
        if (isThanTrung() && target instanceof Player player && !player.isCreative()
                && !player.isSpectator() && !TrungTangMod.hasProtectiveTalisman(player)) {
            // Khong co bua: mot don cua Than Trung la chet ngay, bat ke giap.
            player.kill(level);
            return true;
        }
        return super.doHurtTarget(level, target);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (isManifestation()) return false;

        ItemStack weapon = source.getWeaponItem();
        if (weapon == null || weapon.isEmpty()) {
            if (source.getEntity() instanceof LivingEntity attacker) {
                weapon = attacker.getMainHandItem();
            }
        }
        boolean coated = BloodWeapon.isCoated(weapon);
        boolean enchanted = weapon != null && !weapon.isEmpty() && weapon.isEnchanted();

        // Boss mien nhiem moi sat thuong thong thuong; chi vu khi
        // phu phep hoac phu Huyet Cau moi gay duoc damage.
        if (isThanTrung() && !coated && !enchanted) return false;
        return super.hurtServer(level, source, coated ? amount * 1.5f : amount);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide() || isManifestation()) return;

        if (isThanTrung() && tickCount % 45 == 0 && getTarget() instanceof Player target
                && distanceToSqr(target) > 20 * 20 && distanceToSqr(target) < 70 * 70) {
            double angle = Math.toRadians(target.getYRot());
            double x = target.getX() + Math.sin(angle) * 3.0;
            double z = target.getZ() - Math.cos(angle) * 3.0;
            randomTeleport(x, target.getY(), z, true);
        }

        if (tickCount % 60 == 0 && getTarget() instanceof Player player) {
            if (distanceToSqr(player) < (isTrungTang() ? 64.0 : 100.0)) {
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, isTrungTang() ? 90 : 45, 0));
                if (isTrungTang()) player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));
            }
        }
    }
}
