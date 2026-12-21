package com.fae_feather.cottage_exterior.datagen;

import com.fae_feather.cottage_exterior.CottageExterior;
import com.fae_feather.cottage_exterior.block.ModBlocks;
import com.fae_feather.cottage_exterior.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.data.server.recipe.SingleItemRecipeJsonBuilder;
import net.minecraft.data.server.recipe.SmithingTransformRecipeJsonBuilder;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
  public ModRecipeProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generate(Consumer<RecipeJsonProvider> exporter) {
    for (DyeColor color : DyeColor.values()) {
      offerPlaster(exporter, color, DyeItem.byColor(color));
    }

    offerOvergrownCobblestone(exporter, ModBlocks.OVERGROWN_COBBLESTONE, Items.VINE, Items.MOSSY_COBBLESTONE);
    offerOvergrownCobblestone(exporter, ModBlocks.OVERGROWN_COBBLESTONE_BLUE_FLOWER, Items.CORNFLOWER,
        ModBlocks.OVERGROWN_COBBLESTONE);
    offerOvergrownCobblestone(exporter, ModBlocks.OVERGROWN_COBBLESTONE_PINK_FLOWER, Items.PINK_PETALS,
        ModBlocks.OVERGROWN_COBBLESTONE);
    offerOvergrownCobblestone(exporter, ModBlocks.OVERGROWN_COBBLESTONE_PURPLE_FLOWER, Items.ALLIUM,
        ModBlocks.OVERGROWN_COBBLESTONE);
    offerOvergrownCobblestone(exporter, ModBlocks.OVERGROWN_COBBLESTONE_YELLOW_FLOWER, Items.DANDELION,
        ModBlocks.OVERGROWN_COBBLESTONE);

    ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_FOUNDATION, 4)
        .pattern("D D")
        .pattern("   ")
        .pattern("D D")
        .input('D', Items.COBBLED_DEEPSLATE)
        .criterion(hasItem(Items.COBBLED_DEEPSLATE), conditionsFromItem(Items.COBBLED_DEEPSLATE))
        .offerTo(exporter, modId(getRecipeName(ModBlocks.STONE_FOUNDATION)));
    ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_FOUNDATION_MOSS, 8)
        .pattern("FFF")
        .pattern("FVF")
        .pattern("FFF")
        .input('F', ModBlocks.STONE_FOUNDATION)
        .input('V', Items.VINE)
        .criterion(hasItem(ModBlocks.STONE_FOUNDATION), conditionsFromItem(ModBlocks.STONE_FOUNDATION))
        .criterion(hasItem(Items.VINE), conditionsFromItem(Items.VINE))
        .offerTo(exporter, modId(getRecipeName(ModBlocks.STONE_FOUNDATION_MOSS)));
    offerStonecutting(exporter, ModBlocks.STONE_FOUNDATION, ModBlocks.STONE_FOUNDATION_MOSS_COOL);
    offerStonecutting(exporter, ModBlocks.STONE_FOUNDATION, ModBlocks.STONE_FOUNDATION_MOSS_WARM);

    for (Map.Entry<Block, Block> fullAndSlab : ModBlocks.SLABS.entrySet()) {
      Block block = fullAndSlab.getKey();
      Block slab = fullAndSlab.getValue();
      offerSlabRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, slab, block);
      if (isStone(block)) {
        offerStonecutting(exporter, block, slab, 2);
      }
    }

    offerDaub(exporter, ModBlocks.DAUB_BROWN, Items.BROWN_DYE);
    offerDaub(exporter, ModBlocks.DAUB_ORANGE, Items.ORANGE_DYE);
    offerDaub(exporter, ModBlocks.DAUB_RED, Items.RED_DYE);
    offerDaub(exporter, ModBlocks.DAUB_YELLOW, Items.YELLOW_DYE);

    offerMallet(exporter, ModItems.WOODEN_MALLET, Ingredient.fromTag(ItemTags.PLANKS), Items.OAK_PLANKS);
    offerMallet(exporter, ModItems.STONE_MALLET, Ingredient.fromTag(ItemTags.STONE_TOOL_MATERIALS), Items.COBBLESTONE);
    offerMallet(exporter, ModItems.COPPER_MALLET, Ingredient.ofItems(Items.COPPER_INGOT), Items.COPPER_INGOT);
    offerMallet(exporter, ModItems.IRON_MALLET, Ingredient.ofItems(Items.IRON_INGOT), Items.IRON_INGOT);
    offerMallet(exporter, ModItems.GOLDEN_MALLET, Ingredient.ofItems(Items.GOLD_INGOT), Items.GOLD_INGOT);
    offerMallet(exporter, ModItems.DIAMOND_MALLET, Ingredient.ofItems(Items.DIAMOND), Items.DIAMOND);
    SmithingTransformRecipeJsonBuilder.create(Ingredient.ofItems(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
            Ingredient.ofItems(ModItems.DIAMOND_MALLET), Ingredient.ofItems(Items.NETHERITE_INGOT),
            RecipeCategory.TOOLS, ModItems.NETHERITE_MALLET)
        .criterion(hasItem(Items.NETHERITE_INGOT), conditionsFromItem(Items.NETHERITE_INGOT))
        .offerTo(exporter, modId(getRecipeName(ModItems.NETHERITE_MALLET) + "_smithing"));
  }

  private void offerMallet(Consumer<RecipeJsonProvider> exporter, ItemConvertible mallet, Ingredient material,
                           ItemConvertible unlockItem) {
    ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, mallet)
        .pattern(" MM")
        .pattern(" SM")
        .pattern("S  ")
        .input('M', material)
        .input('S', Items.STICK)
        .criterion(hasItem(unlockItem), conditionsFromItem(unlockItem))
        .offerTo(exporter, modId(getRecipeName(mallet)));
  }

  private void offerDaub(Consumer<RecipeJsonProvider> exporter, ItemConvertible daub, ItemConvertible dye) {
    ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, daub, 4)
        .input(Items.SAND)
        .input(Items.CLAY)
        .input(Items.WHEAT)
        .input(dye)
        .criterion(hasItem(Items.SAND), conditionsFromItem(Items.SAND))
        .criterion(hasItem(Items.CLAY), conditionsFromItem(Items.CLAY))
        .criterion(hasItem(Items.WHEAT), conditionsFromItem(Items.WHEAT))
        .offerTo(exporter, modId(getRecipeName(daub)));
  }

  private void offerPlaster(Consumer<RecipeJsonProvider> exporter, DyeColor color, ItemConvertible dye) {
    Block plaster = ModBlocks.PLASTERS.get(color);
    ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, plaster, 4)
        .input(Items.SAND)
        .input(Items.CLAY)
        .input(dye)
        .criterion(hasItem(Items.SAND), conditionsFromItem(Items.SAND))
        .criterion(hasItem(Items.CLAY), conditionsFromItem(Items.CLAY))
        .criterion(hasItem(dye), conditionsFromItem(dye))
        .offerTo(exporter, modId(getRecipeName(plaster)));
  }

  private void offerOvergrownCobblestone(Consumer<RecipeJsonProvider> exporter, ItemConvertible output,
                                         ItemConvertible plant, ItemConvertible base) {
    ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, output, 8)
        .pattern("CCC")
        .pattern("CFC")
        .pattern("CCC")
        .input('C', Items.MOSSY_COBBLESTONE)
        .input('F', plant)
        .criterion(hasItem(base), conditionsFromItem(base))
        .criterion(hasItem(plant), conditionsFromItem(plant))
        .offerTo(exporter, modId(getRecipeName(output)));
    offerStonecutting(exporter, base, output);
  }

  private void offerStonecutting(Consumer<RecipeJsonProvider> exporter, ItemConvertible input,
                                 ItemConvertible output) {
    offerStonecutting(exporter, input, output, 1);
  }

  private void offerStonecutting(Consumer<RecipeJsonProvider> exporter, ItemConvertible input,
                                 ItemConvertible output, int count) {
    SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(input), RecipeCategory.BUILDING_BLOCKS, output, count)
        .criterion(hasItem(input), conditionsFromItem(input))
        .offerTo(exporter, modId(getRecipeName(input) + "_to_" + getRecipeName(output)));
  }

  private static boolean isStone(Block block) {
    return ModBlocks.OVERGROWN_COBBLESTONES.contains(block) || ModBlocks.MOSSY_STONE_FOUNDATIONS.contains(block)
        || block == ModBlocks.FIELDSTONE || block == ModBlocks.STONE_FOUNDATION;
  }

  private static Identifier modId(String path) {
    return new Identifier(CottageExterior.MOD_ID, path);
  }
}
