package com.fae_feather.cottage_exterior;

import com.fae_feather.cottage_exterior.datagen.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class CottageExteriorDataGenerator implements DataGeneratorEntrypoint {
  @Override
  public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
    FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
    ModBlockTagProvider blockTags = pack.addProvider(ModBlockTagProvider::new);
    pack.addProvider((output, registries) -> new ModItemTagProvider(output, registries, blockTags));
    pack.addProvider(ModLootTableProvider::new);
    pack.addProvider(ModModelProvider::new);
    pack.addProvider(ModRecipeProvider::new);
  }
}
