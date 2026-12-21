package com.fae_feather.cottage_exterior.block;

import com.fae_feather.cottage_exterior.CottageExterior;
import com.fae_feather.cottage_exterior.block.custom.*;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SlabBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class ModBlocks {
  //Plaster
  public static final Map<DyeColor, Block> PLASTERS = registerPlasters();

  //Cobblestone
  public static final Block OVERGROWN_COBBLESTONE = registerBlock("overgrown_cobblestone", new Block(stoneSettings()));
  public static final Block OVERGROWN_COBBLESTONE_BLUE_FLOWER =
      registerBlock("overgrown_cobblestone_blue_flower", new Block(stoneSettings()));
  public static final Block OVERGROWN_COBBLESTONE_PINK_FLOWER =
      registerBlock("overgrown_cobblestone_pink_flower", new Block(stoneSettings()));
  public static final Block OVERGROWN_COBBLESTONE_PURPLE_FLOWER =
      registerBlock("overgrown_cobblestone_purple_flower", new Block(stoneSettings()));
  public static final Block OVERGROWN_COBBLESTONE_YELLOW_FLOWER =
      registerBlock("overgrown_cobblestone_yellow_flower", new Block(stoneSettings()));
  public static final List<Block> OVERGROWN_COBBLESTONES = List.of(OVERGROWN_COBBLESTONE,
      OVERGROWN_COBBLESTONE_BLUE_FLOWER, OVERGROWN_COBBLESTONE_PINK_FLOWER, OVERGROWN_COBBLESTONE_PURPLE_FLOWER,
      OVERGROWN_COBBLESTONE_YELLOW_FLOWER);

  //Daub
  public static final Block DAUB_BROWN = registerBlock("daub_brown", new Block(daubSettings(Blocks.BROWN_TERRACOTTA)));
  public static final Block DAUB_ORANGE = registerBlock("daub_orange", new Block(daubSettings(Blocks.ORANGE_TERRACOTTA)));
  public static final Block DAUB_RED = registerBlock("daub_red", new Block(daubSettings(Blocks.RED_TERRACOTTA)));
  public static final Block DAUB_YELLOW = registerBlock("daub_yellow", new Block(daubSettings(Blocks.YELLOW_TERRACOTTA)));
  public static final List<Block> DAUBS = List.of(DAUB_BROWN, DAUB_ORANGE, DAUB_RED, DAUB_YELLOW);

  //Stone
  public static final Block FIELDSTONE = registerBlock("fieldstone", new Block(stoneSettings()));
  public static final Block STONE_FOUNDATION = registerBlock("stone_foundation", new Block(stoneSettings()));

  //Mossy stone foundation
  public static final Block STONE_FOUNDATION_MOSS = registerBlock("stone_foundation_moss", new Block(stoneSettings()));
  public static final Block STONE_FOUNDATION_MOSS_COOL =
      registerBlock("stone_foundation_moss_cool", new Block(stoneSettings()));
  public static final Block STONE_FOUNDATION_MOSS_WARM =
      registerBlock("stone_foundation_moss_warm", new Block(stoneSettings()));
  public static final List<Block> MOSSY_STONE_FOUNDATIONS =
      List.of(STONE_FOUNDATION_MOSS, STONE_FOUNDATION_MOSS_COOL, STONE_FOUNDATION_MOSS_WARM);

  //Windows
  public static final Block WINDOW_PANE = registerBlock("window_pane", new ConnectedPanelBlock(windowSettings()));

  //Support beams
  public static final Block SUPPORT_BEAM_BLOCK = registerBlock("support_beam_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_ACACIA_BLOCK =
      registerBlock("support_beam_acacia_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_BLACK_BLOCK =
      registerBlock("support_beam_black_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_BROWN_BLOCK =
      registerBlock("support_beam_brown_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_GRAY_BLOCK =
      registerBlock("support_beam_gray_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_GREEN_BLOCK =
      registerBlock("support_beam_green_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_IRON_BLOCK =
      registerBlock("support_beam_iron_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_RED_BLOCK =
      registerBlock("support_beam_red_block", new SupportBeamBlock(beamSettings()));
  public static final Block SUPPORT_BEAM_SPRUCE_BLOCK =
      registerBlock("support_beam_spruce_block", new SupportBeamBlock(beamSettings()));
  public static final List<Block> SUPPORT_BEAMS = List.of(SUPPORT_BEAM_BLOCK, SUPPORT_BEAM_ACACIA_BLOCK,
      SUPPORT_BEAM_BLACK_BLOCK, SUPPORT_BEAM_BROWN_BLOCK, SUPPORT_BEAM_GRAY_BLOCK, SUPPORT_BEAM_GREEN_BLOCK,
      SUPPORT_BEAM_IRON_BLOCK, SUPPORT_BEAM_RED_BLOCK, SUPPORT_BEAM_SPRUCE_BLOCK);

  //Slabs
  public static final Map<Block, Block> SLABS = registerSlabs(Stream.of(
          PLASTERS.values().stream(), OVERGROWN_COBBLESTONES.stream(), DAUBS.stream(),
          Stream.of(FIELDSTONE, STONE_FOUNDATION), MOSSY_STONE_FOUNDATIONS.stream())
      .flatMap(blocks -> blocks)
      .toList());

  private static FabricBlockSettings plasterSettings() {
    return FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF);
  }

  private static FabricBlockSettings stoneSettings() {
    return FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.STONE);
  }

  private static FabricBlockSettings daubSettings(Block terracotta) {
    return FabricBlockSettings.copyOf(terracotta);
  }

  private static FabricBlockSettings windowSettings() {
    return FabricBlockSettings.create().nonOpaque().strength(2f, 3f).sounds(BlockSoundGroup.GLASS);
  }

  private static FabricBlockSettings beamSettings() {
    return FabricBlockSettings.create().nonOpaque().strength(2f).sounds(BlockSoundGroup.TUFF);
  }

  private static Map<DyeColor, Block> registerPlasters() {
    Map<DyeColor, Block> plasters = new EnumMap<>(DyeColor.class);
    for (DyeColor color : DyeColor.values()) {
      plasters.put(color, registerBlock("plaster_" + color.getName(), new Block(plasterSettings())));
    }
    return Collections.unmodifiableMap(plasters);
  }

  private static Map<Block, Block> registerSlabs(List<Block> fullBlocks) {
    Map<Block, Block> slabs = new LinkedHashMap<>();
    for (Block fullBlock : fullBlocks) {
      String name = Registries.BLOCK.getId(fullBlock).getPath() + "_slab";
      slabs.put(fullBlock, registerBlock(name, new SlabBlock(FabricBlockSettings.copyOf(fullBlock))));
    }
    return Collections.unmodifiableMap(slabs);
  }

  private static Block registerBlock(String name, Block block) {
    Identifier id = new Identifier(CottageExterior.MOD_ID, name);
    Registry.register(Registries.ITEM, id, new BlockItem(block, new FabricItemSettings()));
    return Registry.register(Registries.BLOCK, id, block);
  }

  public static void registerModBlocks() {
    CottageExterior.LOGGER.info("Registering ModBlocks for " + CottageExterior.MOD_ID);
  }
}
