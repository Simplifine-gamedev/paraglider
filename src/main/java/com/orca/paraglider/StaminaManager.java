package com.orca.paraglider;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class StaminaManager {
    private static final float MAX_STAMINA = 200.0f; // 10 seconds at 20 ticks/sec
    private static final float STAMINA_DRAIN_NORMAL = 1.0f;
    private static final float STAMINA_DRAIN_SPRINT = 2.5f;
    private static final float STAMINA_REGEN = 2.0f;

    private static final float GLIDE_DESCENT = -0.04f;
    private static final float GLIDE_SPEED = 0.08f;
    private static final float SPRINT_SPEED = 0.16f;

    private static final Map<UUID, Float> playerStamina = new HashMap<>();
    private static final Map<UUID, Boolean> playerGliding = new HashMap<>();

    public static float getStamina(PlayerEntity player) {
        return playerStamina.getOrDefault(player.getUuid(), MAX_STAMINA);
    }

    public static float getMaxStamina() {
        return MAX_STAMINA;
    }

    public static boolean isGliding(PlayerEntity player) {
        return playerGliding.getOrDefault(player.getUuid(), false);
    }

    public static void setGliding(PlayerEntity player, boolean gliding) {
        playerGliding.put(player.getUuid(), gliding);
    }

    public static void tickPlayer(PlayerEntity player) {
        UUID uuid = player.getUuid();
        float stamina = playerStamina.getOrDefault(uuid, MAX_STAMINA);
        boolean gliding = playerGliding.getOrDefault(uuid, false);

        if (player.isOnGround() || player.isTouchingWater() || player.isClimbing()) {
            setGliding(player, false);
            gliding = false;
            stamina = Math.min(MAX_STAMINA, stamina + STAMINA_REGEN);
        } else if (gliding) {
            boolean holding = isHoldingParaglider(player);

            if (!holding || stamina <= 0) {
                setGliding(player, false);
            } else {
                boolean sprinting = player.isSprinting();
                float drain = sprinting ? STAMINA_DRAIN_SPRINT : STAMINA_DRAIN_NORMAL;
                stamina = Math.max(0, stamina - drain);

                float speed = sprinting ? SPRINT_SPEED : GLIDE_SPEED;
                Vec3d lookVec = player.getRotationVector();
                Vec3d horizontalVec = new Vec3d(lookVec.x, 0, lookVec.z).normalize();

                Vec3d velocity = player.getVelocity();
                Vec3d newVelocity = new Vec3d(
                        horizontalVec.x * speed,
                        GLIDE_DESCENT,
                        horizontalVec.z * speed
                );

                player.setVelocity(newVelocity);
                player.fallDistance = 0;
            }
        }

        playerStamina.put(uuid, stamina);
    }

    private static boolean isHoldingParaglider(PlayerEntity player) {
        return player.getMainHandStack().getItem() instanceof ParagliderItem ||
               player.getOffHandStack().getItem() instanceof ParagliderItem;
    }
}
