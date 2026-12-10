package facinghud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public class FacingHud implements ClientModInitializer {
    // Minecraft yaw 0 is south and increases clockwise
    private static final String[] DIRECTIONS = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            int index = Math.floorMod(Math.round(client.player.getYaw() / 45f), 8);
            int x = context.getScaledWindowWidth() / 2;
            // Slightly above the heart row so it clears the XP level number
            int y = context.getScaledWindowHeight() - 45;

            context.drawCenteredTextWithShadow(client.textRenderer, DIRECTIONS[index], x, y, 0xFFFFFF);
        });
    }
}
