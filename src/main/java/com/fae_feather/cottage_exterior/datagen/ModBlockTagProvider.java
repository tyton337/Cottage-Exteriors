package com.fae_feather.cottage_exterior.datagen;

import com.fae_feather.cottage_exterior.block.ModBlocks;
import com.fae_feather.cottage_exterior.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
  public ModBlockTagProvider(FabricDataOutput output,
                             CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
    FabricTagBuilder pickaxe = getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE);
    ModBlocks.PLASTERS.values().forEach(pickaxe::add);
    ModBlocks.OVERGROWN_COBBLESTONES.forEach(pickaxe::add);
    ModBlocks.DAUBS.forEach(pickaxe::add);
    pickaxe.add(ModBlocks.FIELDSTONE, ModBlocks.STONE_FOUNDATION);
    ModBlocks.MOSSY_STONE_FOUNDATIONS.forEach(pickaxe::add);

    FabricTagBuilder slabs = getOrCreateTagBuilder(BlockTags.SLABS);
    ModBlocks.SLABS.values().forEach(slabs::add);
    ModBlocks.SLABS.values().forEach(pickaxe::add);

    FabricTagBuilder axe = getOrCreateTagBuilder(BlockTags.AXE_MINEABLE);
    axe.add(ModBlocks.WINDOW_PANE);
    for (Block beam : ModBlocks.SUPPORT_BEAMS) {
      (beam == ModBlocks.SUPPORT_BEAM_IRON_BLOCK ? pickaxe : axe).add(beam);
      getOrCreateTagBuilder(ModTags.Blocks.MALLET_MINEABLE).add(beam);
    }
  }
}
