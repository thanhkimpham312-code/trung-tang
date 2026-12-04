package vn.trungtang;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * Bùa Trấn Trùng is a passive protective talisman.
 *
 * It must remain in the inventory or offhand to protect from the boss
 * and to empower Kiếm Trừ Tà. Right-clicking does not activate it,
 * consume it, cancel curses, or produce visual effects.
 */
public final class BuaTranTrungItem extends Item {
    public BuaTranTrungItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return InteractionResult.PASS;
    }
}
