package com.fae_feather.cottage_exterior.item;

import com.fae_feather.cottage_exterior.CottageExterior;
import com.fae_feather.cottage_exterior.item.custom.MalletItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {
  //Mallets
  public static final Item WOODEN_MALLET = registerMallet("wooden_mallet", ToolMaterials.WOOD, new FabricItemSettings());
  public static final Item STONE_MALLET = registerMallet("stone_mallet", ToolMaterials.STONE, new FabricItemSettings());
  public static final Item COPPER_MALLET =
      registerMallet("copper_mallet", ModToolMaterials.COPPER, new FabricItemSettings());
  public static final Item IRON_MALLET = registerMallet("iron_mallet", ToolMaterials.IRON, new FabricItemSettings());
  public static final Item GOLDEN_MALLET = registerMallet("golden_mallet", ToolMaterials.GOLD, new FabricItemSettings());
  public static final Item DIAMOND_MALLET =
      registerMallet("diamond_mallet", ToolMaterials.DIAMOND, new FabricItemSettings());
  public static final Item NETHERITE_MALLET =
      registerMallet("netherite_mallet", ToolMaterials.NETHERITE, new FabricItemSettings().fireproof());

  public static final Item TAB_ICON = Registry.register(Registries.ITEM,
      new Identifier(CottageExterior.MOD_ID, "tab_icon"), new Item(new FabricItemSettings()));

  public static final List<Item> MALLETS = List.of(WOODEN_MALLET, STONE_MALLET, COPPER_MALLET, IRON_MALLET,
      GOLDEN_MALLET, DIAMOND_MALLET, NETHERITE_MALLET);

  private static Item registerMallet(String name, ToolMaterial material, FabricItemSettings settings) {
    return Registry.register(Registries.ITEM, new Identifier(CottageExterior.MOD_ID, name),
        new MalletItem(material, settings));
  }

  public static void registerModItems() {
    CottageExterior.LOGGER.info("Registering ModItems for " + CottageExterior.MOD_ID);
    MalletItem.registerAttackHandler();
  }
}
