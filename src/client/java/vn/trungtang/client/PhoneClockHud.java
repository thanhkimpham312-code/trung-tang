package vn.trungtang.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import vn.trungtang.BadHourSystem;
import vn.trungtang.TrungTangMod;

/**
 * Đồng hồ HUD giống màn hình điện thoại, tự đồng bộ với ngày/đêm trong world.
 */
public final class PhoneClockHud {
    private PhoneClockHud() {}

    public static void register() {
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(TrungTangMod.MOD_ID, "phone_clock"),
                PhoneClockHud::render);
    }

    private static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || mc.options.hideGui) return;

        long dayTime = mc.level.getDayTime();
        int hour = BadHourSystem.hour(dayTime);
        int minute = BadHourSystem.minute(dayTime);
        long day = BadHourSystem.dayNumber(dayTime);
        boolean bad = BadHourSystem.isBadHour(dayTime);
        boolean night = BadHourSystem.isNight(dayTime);

        int width = 150;
        int height = 69;
        int x = graphics.guiWidth() - width - 9;
        int y = 9;

        // Vỏ điện thoại, thanh thông báo và các dấu hiệu trạng thái.
        graphics.fill(x - 2, y - 2, x + width + 2, y + height + 2, 0x7F000000);
        graphics.fill(x, y, x + width, y + height, 0xE90B1018);
        graphics.fill(x + 2, y + 2, x + width - 2, y + 17,
                bad ? 0xFF702326 : 0xFF24303B);
        graphics.drawString(mc.font, "TRÙNG TANG", x + 8, y + 5, 0xFFFFF6E5, false);
        // Biểu tượng pin giả lập.
        graphics.fill(x + width - 21, y + 7, x + width - 9, y + 13, 0xFFDDE2E6);
        graphics.fill(x + width - 19, y + 9, x + width - 11, y + 11,
                bad ? 0xFFFF3B3B : 0xFF63D49F);

        String hhmm = String.format("%02d:%02d", hour, minute);
        graphics.drawString(mc.font, hhmm, x + 9, y + 22,
                bad ? 0xFFFF6A6A : 0xFFF1F7FF, true);

        String dayLabel = "Ngày " + day + " | " + (night ? "Ban đêm" : "Ban ngày");
        graphics.drawString(mc.font, dayLabel, x + 9, y + 37, 0xFFCED4DB, false);

        graphics.fill(x + 7, y + 51, x + width - 7, y + 52,
                bad ? 0xFFB83737 : 0xFF42505A);
        graphics.drawString(mc.font,
                bad ? "GIỜ XẤU - TRÙNG TANG" : "Giờ bình an",
                x + 9, y + 55,
                bad ? 0xFFFF6767 : 0xFF95DEB2, false);
    }
}
