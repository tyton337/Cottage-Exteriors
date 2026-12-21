package com.fae_feather.cottage_exterior.item.custom;

import com.fae_feather.cottage_exterior.block.custom.SupportBeamBlock;
import com.fae_feather.cottage_exterior.util.ModTags;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.function.BooleanSupplier;

public class MalletItem extends MiningToolItem {
  private static final float ATTACK_DAMAGE = 1.5f;
  private static final float ATTACK_SPEED = -3.0f;
  private static final float WEAR_CHANCE = 0.32f;
  private static BooleanSupplier freshClickCheck = () -> true;

  public MalletItem(ToolMaterial material, Settings settings) {
    super(ATTACK_DAMAGE, ATTACK_SPEED, material, ModTags.Blocks.MALLET_MINEABLE, settings);
  }

  @Override
  public ActionResult useOnBlock(ItemUsageContext context) {
    World world = context.getWorld();
    BlockState state = world.getBlockState(context.getBlockPos());
    PlayerEntity player = context.getPlayer();
    if (player == null || !(state.getBlock() instanceof SupportBeamBlock)) {
      return super.useOnBlock(context);
    }
    if (!world.isClient) {
      SupportBeamBlock.toggleLock(state, world, context.getBlockPos(), player);
      wear(context.getStack(), player, context.getHand());
    }
    return ActionResult.success(world.isClient);
  }

  public static void setFreshClickCheck(BooleanSupplier check) {
    freshClickCheck = check;
  }

  private static void wear(ItemStack stack, PlayerEntity player, Hand hand) {
    if (player.getRandom().nextFloat() < WEAR_CHANCE) {
      stack.damage(1, player, p -> p.sendToolBreakStatus(hand));
    }
  }

  public static void registerAttackHandler() {
    AttackBlockCallback.EVENT.register((player, world, hand, pos, direction) -> {
      ItemStack stack = player.getStackInHand(hand);
      if (!(stack.getItem() instanceof MalletItem) || player.isSneaking() || !player.canModifyBlocks()) {
        return ActionResult.PASS;
      }
      BlockState state = world.getBlockState(pos);
      if (!(state.getBlock() instanceof SupportBeamBlock)) {
        return ActionResult.PASS;
      }
      if (world.isClient) {
        return freshClickCheck.getAsBoolean() ? ActionResult.SUCCESS : ActionResult.FAIL;
      }
      ServerPlayerEntity serverPlayer = (ServerPlayerEntity) player;
      if (player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(pos)) > ServerPlayNetworkHandler.MAX_BREAK_SQUARED_DISTANCE
          || !world.canPlayerModifyAt(player, pos)
          || player.isBlockBreakingRestricted(world, pos, serverPlayer.interactionManager.getGameMode())) {
        return ActionResult.FAIL;
      }
      if (SupportBeamBlock.cycleType(state, world, pos, player)) {
        wear(stack, player, hand);
      }
      return ActionResult.SUCCESS;
    });
  }
}
