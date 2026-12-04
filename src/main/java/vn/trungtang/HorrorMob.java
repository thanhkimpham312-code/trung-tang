package vn.trungtang;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class HorrorMob extends Monster {
    public static final ResourceKey<DamageType> THAN_TRUNG_DAMAGE = ResourceKey.create(
            Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, "than_trung"));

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
        omenTicks = ticks;
        entityData.set(OMEN, true);
        setNoAi(true);
        setSilent(true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 250)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.FOLLOW_RANGE, 64);
    }

    public static AttributeSupplier.Builder createTrungTangAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 34)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.MOVEMENT_SPEED, 0.29)
                .add(Attributes.FOLLOW_RANGE, 28);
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

    @Override public void tick() {
        super.tick();
        if (!level().isClientSide() && isManifestation() && --omenTicks <= 0) discard();
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        if (isManifestation()) return false;
        if (isThanTrung() && target instanceof Player player && !player.isCreative() && !player.isSpectator()) {
            DamageSource piercing = new DamageSource(level.registryAccess()
                    .lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(THAN_TRUNG_DAMAGE), this);
            boolean protectedByBua = TrungTangMod.hasProtectiveTalisman(player);
            float damage = protectedByBua ? 6.0f : 10000.0f;
            // Notify the message filter before dispatching the lethal damage event.
            if (!protectedByBua || player.getHealth() <= damage) {
                TrungTangMod.silenceNextBossDeath(player);
            }
            return player.hurtServer(level, piercing, damage);
        }
        return super.doHurtTarget(level, target);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (isManifestation()) return false;
        // Thần Trùng is immune to other weapon attacks and projectiles.
        // A DIRECT melee strike with Kiếm Trừ Tà is the one exception.
        // Keeping vanilla attack handling preserves sword cooldown/durability.
        if (isThanTrung() && (source.getEntity() != null || source.getDirectEntity() != null)) {
            if (source.getDirectEntity() instanceof Player attacker
                    && source.getEntity() == attacker
                    && attacker.getMainHandItem().is(ModItems.KIEM_TRU_TA)
                    // Bùa chỉ cần nằm trong túi đồ hoặc tay phụ, không cần cầm.
                    && TrungTangMod.hasProtectiveTalisman(attacker)) {
                return super.hurtServer(level, source, amount);
            }
            return false;
        }
        return super.hurtServer(level, source, amount);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide() || isManifestation()) return;
        if (isThanTrung() && tickCount % 45 == 0 && getTarget() instanceof Player player
                && distanceToSqr(player) > 20 * 20 && distanceToSqr(player) < 70 * 70) {
            double yaw = Math.toRadians(player.getYRot());
            randomTeleport(player.getX() + Math.sin(yaw) * 3.0,
                    player.getY(), player.getZ() - Math.cos(yaw) * 3.0, true);
        }
        if (tickCount % 60 == 0 && getTarget() instanceof Player player
                && distanceToSqr(player) < (isTrungTang() ? 64 : 100)) {
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 45, 0));
        }
    }
}
