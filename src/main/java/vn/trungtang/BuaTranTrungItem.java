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
                mob.discard();
            }
            player.sendSystemMessage(Component.literal("§6Lá bùa bốc sáng. Oan khí quanh bạn đã tan!"));
            ItemStack stack = player.getItemInHand(hand);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResult.SUCCESS;
    }
}
