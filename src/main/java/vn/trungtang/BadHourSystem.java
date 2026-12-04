package vn.trungtang;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.UUID;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.phys.AABB;

/** Starts a 50-block Trùng Tang sequence only during bad hours; completion is time-independent. */
public final class BadHourSystem {
    public static final int RADIUS_BLOCKS = 50;
    public static final int DEATH_INTERVAL_TICKS = 15; // 0.75 seconds at 20 TPS
    private static final int[] BAD_HOURS = {23, 0, 1, 3, 4};
    private static final List<DeathSequence> ACTIVE = new ArrayList<>();
    private static final Set<UUID> MARKED = new HashSet<>();
    private static final Map<ResourceKey<Level>, Integer> PHENOMENON_COUNT = new HashMap<>();
    private static boolean killingByCurse = false;

    private BadHourSystem() {}

    public static int hour(long dayTime) {
        return (int) ((Math.floorMod(dayTime, 24000L) + 6000L) % 24000L / 1000L);
    }
    public static int minute(long dayTime) {
        return (int) ((Math.floorMod(dayTime, 1000L) * 60L) / 1000L);
    }
    public static long dayNumber(long dayTime) {
        return Math.max(1, Math.floorDiv(dayTime, 24000) + 1);
    }
    public static boolean isBadHour(long dayTime) {
        for (int bad : BAD_HOURS) if (bad == hour(dayTime)) return true;
        return false;
    }
    public static boolean isNight(long dayTime) {
        int h = hour(dayTime);
        return h >= 19 || h < 5;
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register((dead, source) -> {
            // Huyết Cẩu is dropped only when the wolf was killed by a player.
            if (dead.getType() == EntityType.WOLF
                    && source.getEntity() instanceof ServerPlayer
                    && dead.level() instanceof ServerLevel wolfLevel) {
                wolfLevel.addFreshEntity(new ItemEntity(wolfLevel, dead.getX(),
                        dead.getY() + 0.2, dead.getZ(), new ItemStack(ModItems.HUYET_CAU)));
            }
            if (!(dead instanceof Mob victim)) return;
            // The boss is fully immune to Trùng Tang: its death never starts
            // a same-species curse and it can never become a marked victim.
            if (victim instanceof HorrorMob horror && horror.isThanTrung()) return;
            if (MARKED.remove(victim.getUUID()) || killingByCurse) return;
            if (!(source.getEntity() instanceof ServerPlayer killer)) return;
            if (!(victim.level() instanceof ServerLevel level)) return;
            // Only a death DURING a bad hour can BEGIN a Trùng Tang sequence.
            // The tick-based sequence below never checks this condition again.
            if (!isBadHour(level.getDayTime())) return;

            // This branch is reached only during a bad hour. Existing
            // marked mobs continue dying after the clock turns normal.
            AABB searchArea = victim.getBoundingBox().inflate(RADIUS_BLOCKS);
            double r2 = (double) RADIUS_BLOCKS * RADIUS_BLOCKS;
            List<Mob> sameKind = level.getEntitiesOfClass(Mob.class, searchArea, mob ->
                    mob != victim && mob.isAlive()
                    && (!(mob instanceof HorrorMob horror) || !horror.isThanTrung())
                    && mob.getType() == victim.getType()
                    && !MARKED.contains(mob.getUUID())
                    && mob.distanceToSqr(victim) <= r2);
            if (sameKind.isEmpty()) return;

            List<UUID> victims = new ArrayList<>();
            for (Mob mob : sameKind) {
                if (MARKED.add(mob.getUUID())) {
                    victims.add(mob.getUUID());
                    mob.setPersistenceRequired();
                }
            }
            if (victims.isEmpty()) return;

            Collections.shuffle(victims);
            ACTIVE.add(new DeathSequence(level, victims));
            killer.sendSystemMessage(Component.literal(
                    "TRÙNG TANG, cả gia đình chết từng người một").withStyle(ChatFormatting.RED));

            int count = PHENOMENON_COUNT.merge(level.dimension(), 1, Integer::sum);
            if (count % 5 == 0) TrungTangMod.spawnBossFor(killer);
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> tickSequences());
    }

    private static void pulse(ServerLevel level, Entity victim, boolean finalPulse) {
        double x = victim.getX();
        double y = victim.getY() + victim.getBbHeight() * 0.55;
        double z = victim.getZ();
        level.sendParticles(ParticleTypes.SMOKE, x, y, z,
                finalPulse ? 36 : 16, 0.6, 0.75, 0.6, 0.015);
        level.sendParticles(ParticleTypes.CRIMSON_SPORE, x, y, z,
                finalPulse ? 45 : 20, 0.65, 0.8, 0.65, 0.025);
    }

    private static void tickSequences() {
        Iterator<DeathSequence> it = ACTIVE.iterator();
        while (it.hasNext()) {
            DeathSequence sequence = it.next();
            if (sequence.next >= sequence.victims.size()) {
                it.remove();
                continue;
            }

            // The marked sequence continues even when a bad hour passes.
            UUID nextId = sequence.victims.get(sequence.next);
            Entity e = sequence.level.getEntity(nextId);
            if (e instanceof Mob next && next.isAlive() && sequence.ticks % 3 == 0) {
                pulse(sequence.level, next, false);
            }
            sequence.ticks++;

            if (sequence.ticks < DEATH_INTERVAL_TICKS) continue;
            sequence.ticks = 0;

            // A marked victim that is temporarily in an unloaded chunk must NOT
            // be forgotten. Prefer an available marked mob; wait for unloaded
            // victims to return after the other victims have died.
            int loadedIndex = -1;
            boolean hasPending = false;
            for (int i = sequence.next; i < sequence.victims.size(); i++) {
                UUID id = sequence.victims.get(i);
                if (!MARKED.contains(id)) continue;
                hasPending = true;
                Entity candidate = sequence.level.getEntity(id);
                if (candidate instanceof HorrorMob horror && horror.isThanTrung()) {
                    MARKED.remove(id); // defense against any stale marked-boss entry
                    continue;
                }
                if (candidate instanceof Mob candidateMob && candidateMob.isAlive()) {
                    loadedIndex = i;
                    break;
                }
            }
            if (!hasPending) {
                it.remove();
                continue;
            }
            if (loadedIndex < 0) continue; // All surviving victims are unloaded.

            Collections.swap(sequence.victims, sequence.next, loadedIndex);
            UUID currentId = sequence.victims.get(sequence.next++);
            Entity victimToKill = sequence.level.getEntity(currentId);
            if (victimToKill instanceof Mob mob && mob.isAlive()
                    && (!(mob instanceof HorrorMob horror) || !horror.isThanTrung())) {
                pulse(sequence.level, mob, true);
                killingByCurse = true;
                try {
                    mob.kill(sequence.level);
                } finally {
                    killingByCurse = false;
                }
            }
            MARKED.remove(currentId);
            // The sequence remains active until each marked mob has actually
            // died (or was killed by another cause), even outside bad hours.
            if (sequence.next >= sequence.victims.size()) it.remove();
        }
    }

    /**
     * A right-clicked Bùa Trấn Trùng breaks the marks on nearby mobs.
     * The queued deaths check MARKED before killing, so cured victims survive.
     * Returns the number of rescued living mobs.
     */
    public static int liftNearbyCurse(ServerPlayer player, double radius) {
        ServerLevel level = player.level();
        double radiusSq = radius * radius;
        int rescued = 0;
        for (Mob mob : level.getEntitiesOfClass(Mob.class,
                player.getBoundingBox().inflate(radius),
                other -> MARKED.contains(other.getUUID())
                        && other.distanceToSqr(player) <= radiusSq)) {
            if (MARKED.remove(mob.getUUID())) rescued++;
        }
        return rescued;
    }

    private static final class DeathSequence {
        final ServerLevel level;
        final List<UUID> victims;
        int next = 0;
        int ticks = 0;
        DeathSequence(ServerLevel level, List<UUID> victims) {
            this.level = level;
            this.victims = victims;
        }
    }
}
