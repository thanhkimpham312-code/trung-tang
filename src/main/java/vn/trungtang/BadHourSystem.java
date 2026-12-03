package vn.trungtang;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.ChatFormatting;
import net.minecraft.world.phys.AABB;

/**
 * Co che Trung Tang:
 * - Gio xau dung gio Minecraft; HUD lay chung quy tac tu class nay.
 * - Nguoi cho giet mot mob vao gio xau se danh dau cac mob cung EntityType
 *   trong ban kinh 50 block. Cac mob da danh dau chet lan luot, theo thu tu ngau nhien.
 * - Mot mob da duoc danh dau khong duoc kich hoat chuoi moi.
 * - Cac truong hop chet do chuoi khong tao them chuoi.
 */
public final class BadHourSystem {
    public static final int RADIUS_BLOCKS = 50;
    // Chinh cac gio xau tai day: 23:00-01:59 va 03:00-04:59.
    private static final int[] BAD_HOURS = {23, 0, 1, 3, 4};

    // Moi cai chet cach nhau 10-40 ticks (0.5-2 giay tai 20 TPS).
    private static final int MIN_DELAY_TICKS = 10;
    private static final int MAX_DELAY_TICKS = 40;
    private static final List<DeathSequence> ACTIVE_SEQUENCES = new ArrayList<>();
    private static final Set<UUID> MARKED_ENTITIES = new HashSet<>();
    private static boolean killingFromSequence = false;

    private BadHourSystem() {}

    public static int hour(long dayTime) {
        return (int) ((Math.floorMod(dayTime, 24000L) + 6000L) % 24000L / 1000L);
    }

    public static int minute(long dayTime) {
        return (int) ((Math.floorMod(dayTime, 1000L) * 60L) / 1000L);
    }

    public static long dayNumber(long dayTime) {
        return Math.max(1L, Math.floorDiv(dayTime, 24000L) + 1L);
    }

    public static boolean isBadHour(long dayTime) {
        int currentHour = hour(dayTime);
        for (int badHour : BAD_HOURS) {
            if (currentHour == badHour) return true;
        }
        return false;
    }

    public static boolean isNight(long dayTime) {
        int h = hour(dayTime);
        return h >= 19 || h < 5;
    }

    private static int nextDelay() {
        return ThreadLocalRandom.current().nextInt(MIN_DELAY_TICKS, MAX_DELAY_TICKS + 1);
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register((deadEntity, source) -> {
            // Huyet Cau: cho/soi (Wolf) bi nguoi choi ha se roi 1 vat pham.
            if (deadEntity.getType() == EntityType.WOLF
                    && source.getEntity() instanceof ServerPlayer
                    && deadEntity.level() instanceof ServerLevel bloodLevel) {
                bloodLevel.addFreshEntity(new ItemEntity(bloodLevel,
                        deadEntity.getX(), deadEntity.getY() + 0.2, deadEntity.getZ(),
                        new ItemStack(ModItems.HUYET_CAU)));
            }
            if (!(deadEntity instanceof Mob victim)) return;

            // Neu mob da bi danh dau chet som, xoa danh dau va khong tao chuoi moi.
            if (MARKED_ENTITIES.remove(victim.getUUID())) return;
            if (killingFromSequence) return;

            // Chi bat dau chuoi khi nguoi cho truc tiep (hoac qua projectile) giet mob.
            if (!(source.getEntity() instanceof ServerPlayer killer)) return;
            if (!(deadEntity.level() instanceof ServerLevel level)) return;
            if (!isBadHour(level.getDayTime())) return;

            // Ban kinh hinh cau 50 block tinh tu vi tri mob vua chet.
            AABB area = victim.getBoundingBox().inflate(RADIUS_BLOCKS);
            double radiusSquared = (double) RADIUS_BLOCKS * RADIUS_BLOCKS;
            List<Mob> sameSpecies = level.getEntitiesOfClass(Mob.class, area, other ->
                    other != victim
                            && other.isAlive()
                            && other.getType() == victim.getType()
                            && !MARKED_ENTITIES.contains(other.getUUID())
                            && (!(other instanceof HorrorMob horror) || !horror.isManifestation())
                            && other.distanceToSqr(victim) <= radiusSquared);

            if (sameSpecies.isEmpty()) return;

            // Danh dau tat ca, nhung xao tron thu tu de tung con chet ngau nhien.
            List<UUID> pending = new ArrayList<>(sameSpecies.size());
            for (Mob other : sameSpecies) {
                UUID id = other.getUUID();
                if (MARKED_ENTITIES.add(id)) {
                    pending.add(id);
                    // Hieu ung phat sang giup nhan biet mob da bi danh dau.
                    other.addEffect(new MobEffectInstance(MobEffects.GLOWING, 12000, 0));
                }
            }

            if (pending.isEmpty()) return;
            Collections.shuffle(pending);
            ACTIVE_SEQUENCES.add(new DeathSequence(level, pending, nextDelay()));
            showOmenBehindNext(level, pending.get(0));

            // Hien dung noi dung thong bao duoc yeu cau (khong them ten mod).
            killer.sendSystemMessage(Component.literal(
                    "TRÙNG TANG, cả gia đình chết từng người một").withStyle(ChatFormatting.RED));
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> tickSequences());
    }

    private static void tickSequences() {
        Iterator<DeathSequence> iterator = ACTIVE_SEQUENCES.iterator();
        while (iterator.hasNext()) {
            DeathSequence sequence = iterator.next();
            if (--sequence.ticksUntilNextDeath > 0) continue;

            // Bo qua mob da chet truoc, despawn, hoac khong con trong level.
            while (sequence.nextIndex < sequence.victims.size()) {
                UUID victimId = sequence.victims.get(sequence.nextIndex++);
                MARKED_ENTITIES.remove(victimId);
                Entity entity = sequence.level.getEntity(victimId);
                if (!(entity instanceof Mob mob) || !mob.isAlive()) continue;

                killingFromSequence = true;
                try {
                    mob.kill(sequence.level);
                } finally {
                    killingFromSequence = false;
                }
                sequence.ticksUntilNextDeath = nextDelay();
                if (sequence.nextIndex < sequence.victims.size()) {
                    showOmenBehindNext(sequence.level, sequence.victims.get(sequence.nextIndex));
                }
                break; // Moi khoang thoi gian chi co mot con chet.
            }

            if (sequence.nextIndex >= sequence.victims.size()) {
                iterator.remove();
            }
        }
    }

    private static void showOmenBehindNext(ServerLevel level, UUID nextId) {
        Entity found = level.getEntity(nextId);
        if (!(found instanceof Mob next) || !next.isAlive()) return;
        // Dung huong nhin cua con sap chet de xuat hien o phia sau no.
        double rad = Math.toRadians(next.getYRot());
        HorrorMob omen = new HorrorMob(ModEntities.THAN_TRUNG, level);
        omen.setPos(next.getX() + Math.sin(rad) * 1.4,
                next.getY(), next.getZ() - Math.cos(rad) * 1.4);
        omen.setYRot(next.getYRot());
        omen.setManifestation(34); // 1.7 giay: bong mo khong tan cong
        level.addFreshEntity(omen);
    }

    private static final class DeathSequence {
        private final ServerLevel level;
        private final List<UUID> victims;
        private int nextIndex = 0;
        private int ticksUntilNextDeath;

        private DeathSequence(ServerLevel level, List<UUID> victims, int firstDelay) {
            this.level = level;
            this.victims = victims;
            this.ticksUntilNextDeath = firstDelay;
        }
    }
}
