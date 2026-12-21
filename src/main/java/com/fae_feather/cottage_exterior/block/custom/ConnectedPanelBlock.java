package com.fae_feather.cottage_exterior.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;

public class ConnectedPanelBlock extends HorizontalFacingBlock {
  public static final EnumProperty<Part> PART = EnumProperty.of("part", Part.class);
  public static final BooleanProperty STANDALONE = BooleanProperty.of("standalone");
  private static final VoxelShape FRAME_NORTH_SOUTH = Block.createCuboidShape(0, 0, 3.5, 16, 16, 12.5);
  private static final VoxelShape FRAME_EAST_WEST = Block.createCuboidShape(3.5, 0, 0, 12.5, 16, 16);
  private static final VoxelShape WITH_SILL_NORTH_SOUTH =
      VoxelShapes.union(FRAME_NORTH_SOUTH, Block.createCuboidShape(0, 0, 0, 16, 1, 16));
  private static final VoxelShape WITH_SILL_EAST_WEST =
      VoxelShapes.union(FRAME_EAST_WEST, Block.createCuboidShape(0, 0, 0, 16, 1, 16));

  public ConnectedPanelBlock(Settings settings) {
    super(settings);
    setDefaultState(getDefaultState().with(FACING, Direction.NORTH).with(PART, Part.SINGLE).with(STANDALONE, false));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING, PART, STANDALONE);
  }

  @Override
  public BlockState getPlacementState(ItemPlacementContext context) {
    BlockState state = getDefaultState().with(FACING, context.getHorizontalPlayerFacing().getOpposite());
    if (context.getPlayer() != null && context.getPlayer().isSneaking()) {
      return state.with(STANDALONE, true);
    }
    BlockView world = context.getWorld();
    BlockPos pos = context.getBlockPos();
    for (Direction direction : new Direction[] {Direction.DOWN, Direction.UP}) {
      BlockState neighbor = world.getBlockState(pos.offset(direction));
      if (neighbor.isOf(this) && !neighbor.get(STANDALONE)) {
        state = state.with(FACING, neighbor.get(FACING));
        break;
      }
    }
    return withPart(state, world, pos);
  }

  @Override
  @SuppressWarnings("deprecation")
  public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
                                              WorldAccess world, BlockPos pos, BlockPos neighborPos) {
    if (state.get(STANDALONE) || direction.getAxis() != Direction.Axis.Y) {
      return state;
    }
    return withPart(state, world, pos);
  }

  @Override
  @SuppressWarnings("deprecation")
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    boolean hasSill = state.get(PART) == Part.SINGLE || state.get(PART) == Part.BOTTOM;
    boolean northSouth = state.get(FACING).getAxis() == Direction.Axis.Z;
    if (hasSill) {
      return northSouth ? WITH_SILL_NORTH_SOUTH : WITH_SILL_EAST_WEST;
    }
    return northSouth ? FRAME_NORTH_SOUTH : FRAME_EAST_WEST;
  }

  @Override
  public BlockState rotate(BlockState state, BlockRotation rotation) {
    return state.with(FACING, rotation.rotate(state.get(FACING)));
  }

  @Override
  public BlockState mirror(BlockState state, BlockMirror mirror) {
    return state.rotate(mirror.getRotation(state.get(FACING)));
  }

  private BlockState withPart(BlockState state, BlockView world, BlockPos pos) {
    boolean below = isJoined(state, world.getBlockState(pos.down()));
    boolean above = isJoined(state, world.getBlockState(pos.up()));
    Part part = below && above ? Part.MIDDLE
        : above ? Part.BOTTOM
        : below ? Part.TOP
        : Part.SINGLE;
    return state.with(PART, part);
  }

  private boolean isJoined(BlockState state, BlockState neighbor) {
    return neighbor.isOf(this) && !neighbor.get(STANDALONE) && neighbor.get(FACING) == state.get(FACING);
  }

  public enum Part implements StringIdentifiable {
    SINGLE("single"),
    BOTTOM("bottom"),
    MIDDLE("middle"),
    TOP("top");

    private final String name;

    Part(String name) {
      this.name = name;
    }

    @Override
    public String asString() {
      return name;
    }
  }
}
