package com.github.mnesikos.orchard.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.util.TriState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class HorizontalFruitBlock extends FruitBlock {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    protected static final VoxelShape[] NORTH_AABB = new VoxelShape[]{
            Block.box(6.0D, 6.0D, 0.0D, 10.0D, 10.0D, 4.0D), Block.box(5.0D, 5.0D, 0.0D, 11.0D, 11.0D, 6.0D), Block.box(4.0D, 4.0D, 0.0D, 12.0D, 12.0D, 8.0D), Block.box(3.0D, 3.0D, 0.0D, 13.0D, 13.0D, 10.0D)
    };
    protected static final VoxelShape[] EAST_AABB = new VoxelShape[]{
            Block.box(12.0D, 6.0D, 6.0D, 16.0D, 10.0D, 10.0D), Block.box(10.0D, 5.0D, 5.0D, 16.0D, 11.0D, 11.0D), Block.box(8.0D, 4.0D, 4.0D, 16.0D, 12.0D, 12.0D), Block.box(6.0D, 3.0D, 3.0D, 16.0D, 13.0D, 13.0D)
    };
    protected static final VoxelShape[] SOUTH_AABB = new VoxelShape[]{
            Block.box(6.0D, 6.0D, 12.0D, 10.0D, 10.0D, 16.0D), Block.box(5.0D, 5.0D, 10.0D, 11.0D, 11.0D, 16.0D), Block.box(4.0D, 4.0D, 8.0D, 12.0D, 12.0D, 16.0D), Block.box(3.0D, 3.0D, 6.0D, 13.0D, 13.0D, 16.0D)
    };
    protected static final VoxelShape[] WEST_AABB = new VoxelShape[]{
            Block.box(0.0D, 6.0D, 6.0D, 4.0D, 10.0D, 10.0D), Block.box(0.0D, 5.0D, 5.0D, 6.0D, 11.0D, 11.0D), Block.box(0.0D, 4.0D, 4.0D, 8.0D, 12.0D, 12.0D), Block.box(0.0D, 3.0D, 3.0D, 10.0D, 13.0D, 13.0D)
    };

    public HorizontalFruitBlock(Supplier<? extends Item> fruitItem, Properties properties) {
        super(fruitItem, properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(getAgeProperty(), 0));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int i = state.getValue(AGE);
        return switch (state.getValue(FACING)) {
            case SOUTH -> SOUTH_AABB[i];
            case WEST -> WEST_AABB[i];
            case EAST -> EAST_AABB[i];
            default -> NORTH_AABB[i];
        };
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(OrchardBlocks.DRAGON_FRUIT_CACTUS);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        return facing == state.getValue(FACING) && !state.canSurvive(level, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos facingPos = pos.relative(state.getValue(FACING));
        BlockState facingState = level.getBlockState(facingPos);
        TriState canSustainPlant = facingState.canSustainPlant(level, facingPos, state.getValue(FACING).getOpposite(), state);
        if (!canSustainPlant.isDefault())
            return canSustainPlant.isTrue();
        return hasSufficientLight(level, pos) && this.mayPlaceOn(facingState, level, facingPos);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState blockState = defaultBlockState();
        LevelReader level = context.getLevel();
        BlockPos blockPos = context.getClickedPos();

        for (Direction direction : context.getNearestLookingDirections()) {
            if (direction.getAxis().isHorizontal()) {
                blockState = blockState.setValue(FACING, direction);
                if (blockState.canSurvive(level, blockPos)) return blockState;
            }
        }

        return null;
    }

    @Override
    public void growCrops(Level level, BlockPos pos, BlockState state) {
        int i = getAge(state) + getBonemealAgeIncrease(level);
        int j = getMaxAge();
        if (i > j) i = j;

        level.setBlock(pos, state.setValue(getAgeProperty(), i), 2);
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, AGE);
    }
}
