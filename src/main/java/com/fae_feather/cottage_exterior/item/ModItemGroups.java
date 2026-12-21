package com.fae_feather.cottage_exterior.item;

import com.fae_feather.cottage_exterior.CottageExterior;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Comparator;

public class ModItemGroups {
  public static final ItemGroup COTTAGE_EXTERIOR_GROUP = Registry.register(Registries.ITEM_GROUP,
      new Identifier(CottageExterior.MOD_ID, "cottage_exterior"),
      FabricItemGroup.builder()
          .displayName(Text.translatable("creativetab.cottage_exterior"))
          .icon(() -> new ItemStack(ModItems.TAB_ICON))
          .entries((displayContext, entries) -> {
            Registries.BLOCK.stream()
                .filter(block -> Registries.BLOCK.getId(block).getNamespace().equals(CottageExterior.MOD_ID))
                .sorted(Comparator.comparing((Block block) -> Registries.BLOCK.getId(block).getPath()))
                .forEach(entries::add);
            ModItems.MALLETS.forEach(entries::add);
          })
          .build());

  public static void registerItemGroups() {
    CottageExterior.LOGGER.info("Registering Item Groups for " + CottageExterior.MOD_ID);
  }
}
