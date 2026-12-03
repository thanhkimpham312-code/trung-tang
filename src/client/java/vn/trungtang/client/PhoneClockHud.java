package vn.trungtang.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import vn.trungtang.BadHourSystem;
import vn.trungtang.TrungTangMod;

/**
 * Chi hien gio Minecraft (HH:mm) tai goc tren ben phai.
 * Gio xau: chu mau do; gio binh thuong: chu mau trang.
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

        long time = mc.level.getDayTime();
        String displayTime = String.format("%02d:%02d",
                BadHourSystem.hour(time), BadHourSystem.minute(time));

        int x = graphics.guiWidth() - mc.font.width(displayTime) - 8;
        int y = 8;
        int color = BadHourSystem.isBadHour(time) ? 0xFFFF3030 : 0xFFFFFFFF;

        graphics.drawString(mc.font, displayTime, x, y, color, true);
    }
}
