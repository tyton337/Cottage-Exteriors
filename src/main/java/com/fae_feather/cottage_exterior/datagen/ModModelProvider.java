package com.fae_feather.cottage_exterior.datagen;

import com.fae_feather.cottage_exterior.CottageExterior;
import com.fae_feather.cottage_exterior.block.ModBlocks;
import com.fae_feather.cottage_exterior.block.custom.ConnectedPanelBlock;
import com.fae_feather.cottage_exterior.block.custom.SupportBeamBlock;
import com.fae_feather.cottage_exterior.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.BlockStateVariant;
import net.minecraft.data.client.BlockStateVariantMap;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Model;
import net.minecraft.data.client.Models;
import net.minecraft.data.client.TextureKey;
import net.minecraft.data.client.TextureMap;
import net.minecraft.data.client.VariantSettings;
import net.minecraft.data.client.VariantsBlockStateSupplier;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
  private static final TextureKey BEAM = TextureKey.of("beam");
  private static final Model[] BEAM_TEMPLATES = new Model[SupportBeamBlock.TYPE_COUNT + 1];
  private static final int BEAM_ITEM_TYPE = 20;
  private static final Map<Block, String> BEAM_TEXTURES = Map.of(
      ModBlocks.SUPPORT_BEAM_BLOCK, "boards_dark_oak",
      ModBlocks.SUPPORT_BEAM_ACACIA_BLOCK, "boards_acacia",
      ModBlocks.SUPPORT_BEAM_BLACK_BLOCK, "boards_black",
      ModBlocks.SUPPORT_BEAM_BROWN_BLOCK, "boards_brown",
      ModBlocks.SUPPORT_BEAM_GRAY_BLOCK, "boards_gray",
      ModBlocks.SUPPORT_BEAM_GREEN_BLOCK, "boards_green",
      ModBlocks.SUPPORT_BEAM_IRON_BLOCK, "kitchen_stove_texture",
      ModBlocks.SUPPORT_BEAM_RED_BLOCK, "boards_red",
      ModBlocks.SUPPORT_BEAM_SPRUCE_BLOCK, "boards_spruce");

  static {
    for (int type = 1; type <= SupportBeamBlock.TYPE_COUNT; type++) {
      BEAM_TEMPLATES[type] = new Model(Optional.of(modId("block/support_beam_template_" + type)), Optional.empty(),
          BEAM, TextureKey.PARTICLE);
    }
  }

  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    for (Map.Entry<Block, Block> fullAndSlab : ModBlocks.SLABS.entrySet()) {
      Block block = fullAndSlab.getKey();
      if (ModBlocks.MOSSY_STONE_FOUNDATIONS.contains(block)) {
        registerRandomCube(blockStateModelGenerator, block, fullAndSlab.getValue(),
            Registries.BLOCK.getId(block).getPath(), 3);
      } else {
        blockStateModelGenerator.registerCubeAllModelTexturePool(block).slab(fullAndSlab.getValue());
      }
    }

    registerWindowPane(blockStateModelGenerator);

    for (Block beam : ModBlocks.SUPPORT_BEAMS) {
      String texture = BEAM_TEXTURES.get(beam);
      if (texture == null) {
        throw new IllegalStateException("No texture in BEAM_TEXTURES for " + Registries.BLOCK.getId(beam));
      }
      String modelPrefix = Registries.BLOCK.getId(beam).getPath().replaceFirst("_block$", "");
      registerSupportBeam(blockStateModelGenerator, beam, modelPrefix, texture);
    }
  }

  private static void registerSupportBeam(BlockStateModelGenerator generator, Block block, String modelPrefix,
                                          String texture) {
    Identifier textureId = modId("block/" + texture);
    TextureMap textures = new TextureMap().put(BEAM, textureId).put(TextureKey.PARTICLE, textureId);
    Identifier[] models = new Identifier[SupportBeamBlock.TYPE_COUNT + 1];
    for (int type = 1; type <= SupportBeamBlock.TYPE_COUNT; type++) {
      models[type] = BEAM_TEMPLATES[type].upload(modId("block/" + modelPrefix + "_" + type), textures,
          generator.modelCollector);
    }

    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(
        BlockStateVariantMap.create(SupportBeamBlock.FACING, SupportBeamBlock.SUPPORT_BEAM_TYPE)
            .register((facing, type) -> {
              BlockStateVariant variant = BlockStateVariant.create().put(VariantSettings.MODEL, models[type]);
              return facing == Direction.NORTH ? variant : variant.put(VariantSettings.Y, yRotation(facing));
            })));
    generator.registerParentedItemModel(block, models[BEAM_ITEM_TYPE]);
  }

  private static void registerRandomCube(BlockStateModelGenerator generator, Block block, Block slab,
                                         String texturePrefix, int count) {
    List<BlockStateVariant> full = new ArrayList<>();
    List<BlockStateVariant> bottom = new ArrayList<>();
    List<BlockStateVariant> top = new ArrayList<>();
    String slabPath = Registries.BLOCK.getId(slab).getPath();
    for (int i = 1; i <= count; i++) {
      TextureMap textures = TextureMap.all(modId("block/" + texturePrefix + "_" + i));
      full.add(variant(Models.CUBE_ALL.upload(modId("block/" + texturePrefix + "_" + i), textures,
          generator.modelCollector)));
      bottom.add(variant(Models.SLAB.upload(modId("block/" + slabPath + "_" + i), textures,
          generator.modelCollector)));
      top.add(variant(Models.SLAB_TOP.upload(modId("block/" + slabPath + "_top_" + i), textures,
          generator.modelCollector)));
    }
    generator.blockStateCollector.accept(
        VariantsBlockStateSupplier.create(block, full.toArray(new BlockStateVariant[0])));
    generator.registerParentedItemModel(block, modId("block/" + texturePrefix + "_1"));

    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(slab).coordinate(
        BlockStateVariantMap.create(SlabBlock.TYPE).registerVariants(type -> switch (type) {
          case BOTTOM -> bottom;
          case TOP -> top;
          case DOUBLE -> full;
        })));
    generator.registerParentedItemModel(slab, modId("block/" + slabPath + "_1"));
  }

  private static BlockStateVariant variant(Identifier model) {
    return BlockStateVariant.create().put(VariantSettings.MODEL, model);
  }

  private static void registerWindowPane(BlockStateModelGenerator generator) {
    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(ModBlocks.WINDOW_PANE).coordinate(
        BlockStateVariantMap.create(ConnectedPanelBlock.FACING, ConnectedPanelBlock.PART)
            .register((facing, part) -> BlockStateVariant.create()
                .put(VariantSettings.MODEL, modId("block/" + switch (part) {
                  case SINGLE -> "window_pane_sil";
                  case BOTTOM -> "window_pane_bottom";
                  case MIDDLE -> "window_pane_middle";
                  case TOP -> "window_pane_top";
                }))
                .put(VariantSettings.Y, yRotation(facing)))));
    generator.registerParentedItemModel(ModBlocks.WINDOW_PANE, modId("block/window_pane_sil"));
  }

  private static VariantSettings.Rotation yRotation(Direction facing) {
    return switch (facing) {
      case EAST -> VariantSettings.Rotation.R90;
      case SOUTH -> VariantSettings.Rotation.R180;
      case WEST -> VariantSettings.Rotation.R270;
      default -> VariantSettings.Rotation.R0;
    };
  }

  @Override
  public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.register(ModItems.TAB_ICON, Models.GENERATED);
    for (Item mallet : ModItems.MALLETS) {
      itemModelGenerator.register(mallet, Models.HANDHELD);
    }
  }

  private static Identifier modId(String path) {
    return new Identifier(CottageExterior.MOD_ID, path);
  }
}
