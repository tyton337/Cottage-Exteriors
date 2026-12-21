package com.fae_feather.cottage_exterior.item;

import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

import java.util.function.Supplier;

public enum ModToolMaterials implements ToolMaterial {
  COPPER(1, 190, 5.0f, 1.0f, 13, () -> Ingredient.ofItems(Items.COPPER_INGOT));

  private final int miningLevel;
  private final int durability;
  private final float miningSpeed;
  private final float attackDamage;
  private final int enchantability;
  private final Supplier<Ingredient> repairIngredient;

  ModToolMaterials(int miningLevel, int durability, float miningSpeed, float attackDamage, int enchantability,
                   Supplier<Ingredient> repairIngredient) {
    this.miningLevel = miningLevel;
    this.durability = durability;
    this.miningSpeed = miningSpeed;
    this.attackDamage = attackDamage;
    this.enchantability = enchantability;
    this.repairIngredient = repairIngredient;
  }

  @Override
  public int getDurability() {
    return durability;
  }

  @Override
  public float getMiningSpeedMultiplier() {
    return miningSpeed;
  }

  @Override
  public float getAttackDamage() {
    return attackDamage;
  }

  @Override
  public int getMiningLevel() {
    return miningLevel;
  }

  @Override
  public int getEnchantability() {
    return enchantability;
  }

  @Override
  public Ingredient getRepairIngredient() {
    return repairIngredient.get();
  }
}
