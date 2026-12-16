package com.github.mnesikos.orchard.block;

import com.github.mnesikos.orchard.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.CommonHooks;

public class StrippedCinnamonBlock extends RotatedPillarBlock implements BonemealableBlock {
    public StrippedCinnamonBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void onBlockStateChange(LevelReader level, BlockPos pos, BlockState oldState, BlockState newState) {
        if (!level.isClientSide() && Config.DAILY_GROWTH.get()) ((ServerLevel) level).scheduleTick(pos, this, 10);
        super.onBlockStateChange(level, pos, oldState, newState);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (Config.DAILY_GROWTH.get()) {
            level.scheduleTick(pos, this, 10);
            long dayTime = level.getDayTime() % 24000;
            growthTick(level, pos, state, dayTime >= Config.DAILY_TIME_MIN.get() && dayTime < Config.DAILY_TIME_MIN.get() + 10);
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!Config.DAILY_GROWTH.get())
            growthTick(level, pos, state, random.nextInt(8) == 0);
    }

    public void growthTick(ServerLevel level, BlockPos pos, BlockState state, boolean chance) {
        if (!level.isAreaLoaded(pos, 1))
            return; // Forge: prevent loading unloaded chunks when checking neighbor's light
        if (level.getRawBrightness(pos, 0) >= 9) {
            if (CommonHooks.canCropGrow(level, pos, state, chance)) {
                BlockState growthState = OrchardBlocks.CINNAMON_LOG.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, state.getValue(RotatedPillarBlock.AXIS));
                level.setBlock(pos, growthState, 2);
                CommonHooks.fireCropGrowPost(level, pos, state);
                level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(growthState));
            }
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return random.nextInt(8) == 0;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockState growthState = OrchardBlocks.CINNAMON_LOG.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, state.getValue(RotatedPillarBlock.AXIS));
        level.setBlock(pos, growthState, 2);
    }
}
