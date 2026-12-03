package vn.trungtang;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BuaTranTrungItem extends Item {
    public BuaTranTrungItem(Properties properties) { super(properties); }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && player instanceof ServerPlayer sp) {
            TrungTangMod.liftCurse(sp);
            for (HorrorMob mob : level.getEntitiesOfClass(HorrorMob.class, player.getBoundingBox().inflate(24))) {
                if (mob.isTrungTang() || mob.isManifestation()) mob.discard();
            }
            sp.sendSystemMessage(Component.literal("§6Lá bùa bốc sáng. Oan khí quanh bạn đã tan!"));
            ItemStack stack = player.getItemInHand(hand);
            // Bua khi cam o tay la la chan cho phep player dau voi Than Trung.
            // Neu boss o gan, giu lai bua de co the chien dau; chuot phai khong giup giet boss.
            boolean bossNearby = !level.getEntitiesOfClass(HorrorMob.class,
                    player.getBoundingBox().inflate(24), mob -> mob.isThanTrung() && !mob.isManifestation()).isEmpty();
            if (!bossNearby && !player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResult.SUCCESS;
    }
}
