package com.github.mnesikos.orchard.levelgen;

import com.github.mnesikos.orchard.Orchard;
import com.github.mnesikos.orchard.block.HorizontalFruitBlock;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashSet;
import java.util.Set;

public class FruitDecorator extends TreeDecorator {
    public static final DeferredRegister<TreeDecoratorType<?>> REGISTRAR = DeferredRegister.create(Registries.TREE_DECORATOR_TYPE, Orchard.MOD_ID);
    public static final DeferredHolder<TreeDecoratorType<?>, TreeDecoratorType<FruitDecorator>> FRUIT_DECORATOR = REGISTRAR.register("fruit", () -> new TreeDecoratorType<>(FruitDecorator.CODEC));
    public static final MapCodec<FruitDecorator> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(
            BlockStateProvider.CODEC.fieldOf("block_provider").forGetter((decorator) -> decorator.blockProvider),
            IntProvider.codec(0, 16).fieldOf("fruit_count").forGetter((decorator) -> decorator.fruitCount),
            Codec.BOOL.optionalFieldOf("horizontal_directional", false).forGetter((decorator) -> decorator.horizontalDirectional)
    ).apply(instance, FruitDecorator::new));
    protected final BlockStateProvider blockProvider;
    protected final IntProvider fruitCount;
    protected final boolean horizontalDirectional;

    public FruitDecorator(BlockStateProvider blockProvider, IntProvider fruitCount) {
        this(blockProvider, fruitCount, false);
    }

    public FruitDecorator(BlockStateProvider blockProvider, IntProvider fruitCount, boolean horizontalDirectional) {
        this.blockProvider = blockProvider;
        this.fruitCount = fruitCount;
        this.horizontalDirectional = horizontalDirectional;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return FruitDecorator.FRUIT_DECORATOR.get();
    }

    @Override
    public void place(Context context) {
        Set<BlockPos> set = new HashSet<>();
        RandomSource random = context.random();
        int fruits = random.nextInt(fruitCount.getMinValue(), fruitCount.getMaxValue());

        if (horizontalDirectional) {
            for (BlockPos pos : Util.shuffledCopy(context.logs(), random)) {
                if (fruits <= 0) break;
                for (Direction direction : Direction.Plane.HORIZONTAL) {
                    if (fruits > 0 && random.nextBoolean()) {
                        Direction opposite = direction.getOpposite();
                        BlockPos blockPos = pos.offset(opposite.getStepX(), 0, opposite.getStepZ());
                        if (!set.contains(blockPos) && context.isAir(blockPos)) {
                            set.add(blockPos.immutable());
                            context.setBlock(blockPos, blockProvider.getState(random, blockPos).setValue(HorizontalFruitBlock.FACING, direction));
                            fruits--;
                        }
                    }
                }
            }

        } else {
            for (BlockPos pos : Util.shuffledCopy(context.leaves(), random)) {
                if (fruits <= 0) break;
                BlockPos blockPos = pos.relative(Direction.DOWN);
                if (!set.contains(blockPos) && context.isAir(blockPos)) {
                    set.add(blockPos.immutable());
                    context.setBlock(blockPos, blockProvider.getState(random, blockPos));
                    fruits--;
                }
            }
        }
    }
}
