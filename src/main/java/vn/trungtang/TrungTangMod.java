package vn.trungtang;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.Heightmap;

public final class TrungTangMod implements ModInitializer {
    public static final String MOD_ID = "trungtang";
    private static final Set<String> SILENCED_BOSS_DEATHS = new HashSet<>();

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
        BadHourSystem.register();

        // The boss's victims do not produce a publicly broadcast death message.
        ServerMessageEvents.ALLOW_GAME_MESSAGE.register((server, message, overlay) -> {
            if (!overlay && message.getContents() instanceof TranslatableContents translatable
                    && translatable.getKey().startsWith("death.")
                    && SILENCED_BOSS_DEATHS.stream().anyMatch(
                    name -> message.getString().contains(name))) {
                return false;
            }
            return true;
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((dead, source) -> {
            if (!(dead instanceof ServerPlayer player)) return;
            if (source.getEntity() instanceof HorrorMob boss && boss.isThanTrung()) {
                SILENCED_BOSS_DEATHS.add(player.getName().getString());
            }
            // Any player death immediately removes the Thần Trùng targeting them.
            {
                ServerLevel level = player.level();
                var vanishing = new ArrayList<HorrorMob>();
                for (Entity entity : level.getAllEntities()) {
                    if (entity instanceof HorrorMob mob && mob.isThanTrung()
                            && mob.getTarget() == player) {
                        vanishing.add(mob);
                    }
                }
                vanishing.forEach(Entity::discard);
            }
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> SILENCED_BOSS_DEATHS.clear());
    }

    public static void silenceNextBossDeath(Player player) {
        SILENCED_BOSS_DEATHS.add(player.getName().getString());
    }

    public static boolean hasProtectiveTalisman(Player player) {
        for (ItemStack stack : player.getInventory().getNonEquipmentItems()) {
            if (stack.is(ModItems.BUA_TRAN_TRUNG)) return true;
        }
        return player.getOffhandItem().is(ModItems.BUA_TRAN_TRUNG);
    }

    /** Called once for each fifth completed Trùng Tang chain startup. */
    public static boolean spawnBossFor(ServerPlayer player) {
        if (player.isCreative() || player.isSpectator()) return false;
        ServerLevel level = player.level();
        for (int attempt = 0; attempt < 16; attempt++) {
            int dx = level.random.nextInt(31) - 15;
            int dz = level.random.nextInt(31) - 15;
            if (dx * dx + dz * dz < 49) continue;
            int x = player.blockPosition().getX() + dx;
            int z = player.blockPosition().getZ() + dz;
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            if (Math.abs(y - player.getBlockY()) > 8) continue;
            BlockPos at = new BlockPos(x, y, z);
            if (!level.getBlockState(at).isAir() || !level.getBlockState(at.above()).isAir()) continue;

            HorrorMob boss = new HorrorMob(ModEntities.THAN_TRUNG, level);
            boss.setPos(x + 0.5, y, z + 0.5);
            boss.setTarget(player);
            return level.addFreshEntity(boss);
        }
        // Fallback for caves or steep terrain: appear near the player even when
        // the surface is too far away for the normal spawning algorithm.
        BlockPos fallback = player.blockPosition().offset(3, 0, 0);
        if (!level.getBlockState(fallback).isAir()
                || !level.getBlockState(fallback.above()).isAir()) {
            fallback = player.blockPosition();
        }
        HorrorMob boss = new HorrorMob(ModEntities.THAN_TRUNG, level);
        boss.setPos(fallback.getX() + 0.5, fallback.getY(), fallback.getZ() + 0.5);
        boss.setTarget(player);
        return level.addFreshEntity(boss);
    }

    /** Reserved for future talisman curse-cancel effects. */
    public static void liftCurse(ServerPlayer player) {}
}
