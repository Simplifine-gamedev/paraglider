package com.orca.paraglider;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class ParagliderClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                StaminaManager.tickPlayer(client.player);
            }
        });

        HudRenderCallback.EVENT.register(this::renderStaminaBar);
    }

    private void renderStaminaBar(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        boolean holdingParaglider = client.player.getMainHandStack().getItem() instanceof ParagliderItem ||
                                   client.player.getOffHandStack().getItem() instanceof ParagliderItem;

        if (!holdingParaglider) return;

        float stamina = StaminaManager.getStamina(client.player);
        float maxStamina = StaminaManager.getMaxStamina();
        float staminaPercent = stamina / maxStamina;

        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        int barWidth = 80;
        int barHeight = 6;
        int x = (screenWidth - barWidth) / 2;
        int y = screenHeight - 50;

        context.fill(x - 1, y - 1, x + barWidth + 1, y + barHeight + 1, 0xFF000000);
        context.fill(x, y, x + barWidth, y + barHeight, 0xFF333333);

        int fillWidth = (int) (barWidth * staminaPercent);
        int color = staminaPercent > 0.3f ? 0xFF00FF00 : 0xFFFF0000;
        context.fill(x, y, x + fillWidth, y + barHeight, color);

        if (StaminaManager.isGliding(client.player)) {
            context.drawCenteredTextWithShadow(client.textRenderer, "Gliding", screenWidth / 2, y - 12, 0xFFFFFF);
        }
    }
}
