package com.fae_feather.cottage_exterior.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.text.Text;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class SupportBeamBlock extends HorizontalFacingBlock {
  public static final int TYPE_COUNT = 36;
  public static final IntProperty SUPPORT_BEAM_TYPE = IntProperty.of("support_beam_type", 1, TYPE_COUNT);
  public static final BooleanProperty IS_LOCKED = BooleanProperty.of("is_locked");
  private static final VoxelShape NORTH_SHAPE =
      Block.createCuboidShape(0.0, 0.0, 15.0, 16.0, 16.0, 16.0);
  private static final VoxelShape SOUTH_SHAPE =
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 1.0);
  private static final VoxelShape EAST_SHAPE =
      Block.createCuboidShape(0.0, 0.0, 0.0, 1.0, 16.0, 16.0);
  private static final VoxelShape WEST_SHAPE =
      Block.createCuboidShape(15.0, 0.0, 0.0, 16.0, 16.0, 16.0);

  public SupportBeamBlock(Settings settings) {
    super(settings);
    this.setDefaultState(this.stateManager.getDefaultState()
        .with(FACING, Direction.NORTH)
        .with(SUPPORT_BEAM_TYPE, 1)
        .with(IS_LOCKED, false));
  }

  public static void toggleLock(BlockState state, World world, BlockPos pos, PlayerEntity player) {
    boolean isLocked = !state.get(IS_LOCKED);
    world.setBlockState(pos, state.with(IS_LOCKED, isLocked), Block.NOTIFY_ALL);
    player.sendMessage(Text.literal(isLocked ? "Support Beam is locked" : "Support Beam is unlocked"), true);
  }

  public static boolean cycleType(BlockState state, World world, BlockPos pos, PlayerEntity player) {
    if (state.get(IS_LOCKED)) {
      player.sendMessage(Text.literal("Support Beam is currently locked"), true);
      return false;
    }
    int beamType = state.get(SUPPORT_BEAM_TYPE) % TYPE_COUNT + 1;
    world.setBlockState(pos, state.with(SUPPORT_BEAM_TYPE, beamType), Block.NOTIFY_ALL);
    player.sendMessage(Text.literal("Support Beam changed to type " + beamType), true);
    return true;
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(SUPPORT_BEAM_TYPE, FACING, IS_LOCKED);
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    return this.getDefaultState()
        .with(FACING, context.getHorizontalPlayerFacing().getOpposite())
        .with(IS_LOCKED, false);
  }

  @Override
  public BlockState rotate(BlockState state, BlockRotation rotation) {
    return state.with(FACING, rotation.rotate(state.get(FACING)));
  }

  @Override
  public BlockState mirror(BlockState state, BlockMirror mirror) {
    return state.rotate(mirror.getRotation(state.get(FACING)));
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return switch (state.get(FACING)) {
      case SOUTH -> SOUTH_SHAPE;
      case EAST -> EAST_SHAPE;
      case WEST -> WEST_SHAPE;
      default -> NORTH_SHAPE;
    };
  }
}
