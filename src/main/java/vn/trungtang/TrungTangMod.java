package vn.trungtang;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class TrungTangMod implements ModInitializer {
    public static final String MOD_ID = "trungtang";
    private static final Map<UUID, Integer> CURSES = new HashMap<>();
    private static final Map<UUID, Long> BOSS_NEXT_ALLOWED = new HashMap<>();

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
        BadHourSystem.register();

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            if (!alive) {
                CURSES.merge(newPlayer.getUUID(), 3, Math::max);
                newPlayer.sendSystemMessage(Component.literal("§4Trùng tang đã đánh dấu bạn... Hãy chế tạo Bùa Trấn Trùng!"));
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 100 != 0) return;
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                ServerLevel level = player.level();
                if (!level.dimension().equals(Level.OVERWORLD) || !BadHourSystem.isNight(level.getDayTime()) || player.isSpectator() || player.isCreative()) continue;
                if (!level.getEntitiesOfClass(HorrorMob.class, player.getBoundingBox().inflate(40),
                        mob -> !mob.isManifestation()).isEmpty()) continue;

                int curse = CURSES.getOrDefault(player.getUUID(), 0);
                // Thinh thoang nguoi choi bi trung tang vao gio xau;
                // mot Than Trung THAT su xuat hien de san duoi. Cooldown chong spam.
                long now = server.getTickCount();
                long nextAllowed = BOSS_NEXT_ALLOWED.getOrDefault(player.getUUID(), 0L);
                if (BadHourSystem.isBadHour(level.getDayTime())
                        && now >= nextAllowed
                        && ThreadLocalRandom.current().nextInt(70) == 0
                        && spawnNear(level, player, ModEntities.THAN_TRUNG)) {
                    BOSS_NEXT_ALLOWED.put(player.getUUID(), now + 24000L);
                    CURSES.merge(player.getUUID(), 1, Math::max);
                    player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 180, 0));
                    player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 180, 0));
                    player.sendSystemMessage(Component.literal(
                            "§4THẦN TRÙNG ĐÃ TÌM THẤY BẠN! Cầm Bùa Trấn Trùng để sống sót."));
                } else if (curse > 0) {
                    if (ThreadLocalRandom.current().nextInt(8) == 0 && spawnNear(level, player, ModEntities.TRUNG_TANG)) {
                        CURSES.put(player.getUUID(), curse - 1);
                        player.sendSystemMessage(Component.literal("§cMột tiếng gọi tên vang lên trong màn đêm..."));
                    }
                } else if (ThreadLocalRandom.current().nextInt(70) == 0) {
                    spawnNear(level, player, ModEntities.TRUNG_TANG);
                }
            }
        });
    }

    public static void liftCurse(ServerPlayer player) {
        CURSES.remove(player.getUUID());
    }

    public static boolean hasProtectiveTalisman(net.minecraft.world.entity.player.Player player) {
        return player.getMainHandItem().is(ModItems.BUA_TRAN_TRUNG)
                || player.getOffhandItem().is(ModItems.BUA_TRAN_TRUNG);
    }

    private static boolean spawnNear(ServerLevel level, ServerPlayer player, EntityType<HorrorMob> type) {
        for (int attempt = 0; attempt < 10; attempt++) {
            int dx = ThreadLocalRandom.current().nextInt(-22, 23);
            int dz = ThreadLocalRandom.current().nextInt(-22, 23);
            if (dx * dx + dz * dz < 100) continue;
            int x = player.blockPosition().getX() + dx;
            int z = player.blockPosition().getZ() + dz;
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            if (Math.abs(y - player.blockPosition().getY()) > 8) continue;
            BlockPos pos = new BlockPos(x, y, z);
            if (!level.getBlockState(pos).isAir() || !level.getBlockState(pos.above()).isAir()) continue;
            HorrorMob mob = new HorrorMob(type, level);
            mob.setPos(x + 0.5, y, z + 0.5);
            mob.setYRot(ThreadLocalRandom.current().nextFloat() * 360f);
            mob.setTarget(player);
            return level.addFreshEntity(mob);
        }
        return false;
    }
}
