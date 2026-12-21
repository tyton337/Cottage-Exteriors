package com.fae_feather.cottage_exterior.util;

import com.fae_feather.cottage_exterior.CottageExterior;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
  public static class Blocks {
    public static final TagKey<Block> MALLET_MINEABLE =
        TagKey.of(RegistryKeys.BLOCK, new Identifier(CottageExterior.MOD_ID, "mineable/mallet"));
  }
}
