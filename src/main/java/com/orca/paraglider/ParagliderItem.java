package com.orca.paraglider;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class ParagliderItem extends Item {
    public ParagliderItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);

        if (!player.isOnGround()) {
            StaminaManager.setGliding(player, true);
            return TypedActionResult.success(stack);
        }

        return TypedActionResult.pass(stack);
    }
}
