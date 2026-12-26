package com.memoclient.modules;

import com.memoclient.Category;
import com.memoclient.Module;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class HudInfoModule extends Module {
    public HudInfoModule() {
        super("HudInfo", Category.VISUALS, GLFW.GLFW_KEY_UNKNOWN);
        setEnabled(true);
    }

    @Override
    protected void onEnable() {
        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("[MemoClient] HudInfo aktif."), false);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("[MemoClient] HudInfo kapandi."), false);
        }
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
    }
}
