package vn.trungtang;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * Bùa Trấn Trùng works when right-clicking either air OR a block.
 * It breaks nearby Trùng Tang marks and disperses normal spectral mobs,
 * while a real Thần Trùng boss cannot be removed with right-click.
 */
public final class BuaTranTrungItem extends Item {
    private static final double RADIUS = 24.0;

    public BuaTranTrungItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        return activate(level, player, hand);
    }

    // When aiming at blocks, vanilla may choose useOn instead of Item.use.
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        return activate(context.getLevel(), player, context.getHand());
    }

    private InteractionResult activate(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!stack.is(ModItems.BUA_TRAN_TRUNG)) return InteractionResult.PASS;

        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer sp)) return InteractionResult.SUCCESS;
        ServerLevel serverLevel = sp.level();

        int rescued = BadHourSystem.liftNearbyCurse(sp, RADIUS);
        int dispersed = 0;
        for (HorrorMob mob : serverLevel.getEntitiesOfClass(
                HorrorMob.class, player.getBoundingBox().inflate(RADIUS))) {
            if (mob.isTrungTang() || mob.isManifestation()) {
                mob.discard();
                dispersed++;
            }
        }

        // A real boss is never dispelled; keep the talisman as inventory armor
        // while fighting a Thần Trùng within the protective radius.
        boolean bossNearby = !serverLevel.getEntitiesOfClass(
                HorrorMob.class, player.getBoundingBox().inflate(RADIUS),
                mob -> mob.isThanTrung() && !mob.isManifestation()).isEmpty();

        serverLevel.sendParticles(ParticleTypes.ENCHANT,
                player.getX(), player.getY() + 1, player.getZ(),
                42, 0.9, 0.85, 0.9, 0.09);

        if (rescued > 0 || dispersed > 0) {
            sp.sendSystemMessage(Component.literal("§6Bùa Trấn Trùng đã hóa giải lời nguyền! "
                    + rescued + " sinh vật thoát khỏi Trùng Tang, "
                    + dispersed + " tà ma bị xua đuổi."));
            if (!bossNearby && !player.getAbilities().instabuild) stack.shrink(1);
        } else {
            sp.sendSystemMessage(Component.literal(
                    bossNearby
                            ? "§eBùa Trấn Trùng đang bảo vệ bạn trước Thần Trùng."
                            : "§eBùa Trấn Trùng phát sáng, nhưng quanh đây không có lời nguyền."));
        }
        return InteractionResult.SUCCESS;
    }
}
