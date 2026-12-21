package com.fae_feather.cottage_exterior.datagen;

import com.fae_feather.cottage_exterior.CottageExterior;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.SlabBlock;
import net.minecraft.registry.Registries;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    Registries.BLOCK.stream()
        .filter(block -> Registries.BLOCK.getId(block).getNamespace().equals(CottageExterior.MOD_ID))
        .forEach(block -> {
          if (block instanceof SlabBlock) {
            addDrop(block, slabDrops(block));
          } else {
            addDrop(block);
          }
        });
  }
}
