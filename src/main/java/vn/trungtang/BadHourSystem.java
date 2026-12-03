package vn.trungtang;

import java.util.List;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;

/**
 * Trùng tang giờ xấu:
 * - Giờ Minecraft: 0 tick = 06:00, 6000 tick = 12:00, 12000 tick = 18:00.
 * - Các giờ xấu mặc định: 23:00-01:59 và 03:00-04:59.
 * - Khi người chơi giết một Mob, mọi Mob cùng EntityType trong phạm vi 32 block sẽ chết.
 * - Không áp dụng với người chơi, không kích hoạt dây chuyền vô hạn.
 */
public final class BadHourSystem {
    public static final int RADIUS_BLOCKS = 32;
    // Có thể chỉnh các giờ tại đây (0 đến 23).
    private static final int[] BAD_HOURS = {23, 0, 1, 3, 4};
    private static boolean resolvingChain = false;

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

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register((deadEntity, source) -> {
            if (resolvingChain || !(deadEntity instanceof Mob victim)) return;
            if (!(source.getEntity() instanceof ServerPlayer killer)) return;
            if (!(deadEntity.level() instanceof ServerLevel serverLevel)) return;
            if (!isBadHour(serverLevel.getDayTime())) return;

            // Lấy danh sách trước khi bắt đầu giết để tránh thay đổi collection lúc duyệt.
            AABB area = victim.getBoundingBox().inflate(RADIUS_BLOCKS);
            double radiusSq = (double) RADIUS_BLOCKS * RADIUS_BLOCKS;
            List<Mob> sameKind = serverLevel.getEntitiesOfClass(Mob.class, area, other ->
                    other != victim && other.isAlive()
                            && other.getType() == victim.getType()
                            && other.distanceToSqr(victim) <= radiusSq);

            if (sameKind.isEmpty()) return;

            resolvingChain = true;
            try {
                for (Mob other : sameKind) {
                    if (other.isAlive()) {
                        other.kill(serverLevel);
                    }
                }
            } finally {
                resolvingChain = false;
            }
            killer.sendSystemMessage(Component.literal(
                    "§4[TRÙNG TANG] §cGiờ xấu! " + sameKind.size()
                            + " sinh vật cùng loài đã chết theo!"));
        });
    }
}
