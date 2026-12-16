package com.github.mnesikos.orchard.block;

import com.github.mnesikos.orchard.item.OrchardItems;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.ItemAbilities;

public class CinnamonBlock extends RotatedPillarBlock {
    public CinnamonBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.is(ItemTags.AXES) && stack.getItem().canPerformAction(stack, ItemAbilities.AXE_STRIP)) {
            popResource(level, pos, new ItemStack(OrchardItems.CINNAMON.get(), 1));
        }

        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }
}
