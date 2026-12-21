package com.fae_feather.cottage_exterior;

import com.fae_feather.cottage_exterior.block.ModBlocks;
import com.fae_feather.cottage_exterior.item.ModItemGroups;
import com.fae_feather.cottage_exterior.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CottageExterior implements ModInitializer {
  public static final String MOD_ID = "cottage_exterior";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  @Override
  public void onInitialize() {
    ModItemGroups.registerItemGroups();
    ModBlocks.registerModBlocks();
    ModItems.registerModItems();
  }
}
