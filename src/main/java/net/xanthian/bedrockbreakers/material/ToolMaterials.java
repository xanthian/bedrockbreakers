package net.xanthian.bedrockbreakers.material;

import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.xanthian.bedrockbreakers.item.ModItems;

import java.util.function.Supplier;

public enum ToolMaterials implements ToolMaterial {

    OBSIDIAN_INFUSED_DIAMOND(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 2000, 3F, 1F, 0, () ->
            Ingredient.ofItems(ModItems.OBSIDIAN_INFUSED_DIAMOND)),
    BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 4000, 4F, 1F, 0, () ->
            Ingredient.ofItems(ModItems.BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND));

    private final TagKey<Block> inverseTag;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    ToolMaterials(TagKey<Block> inverseTag, int itemDurability,
                  float miningSpeed, float attackDamage, int enchantability, Supplier<Ingredient> repairIngredient) {
        this.inverseTag = inverseTag;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = repairIngredient;
    }

    void Materials(int i, int i1, float v, float v1, int i2, Object o) {
    }

    public int getDurability() {
        return this.itemDurability;
    }

    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    public float getAttackDamage() {
        return this.attackDamage;
    }

    public TagKey<Block> getInverseTag() {
        return this.inverseTag;
    }

    public int getEnchantability() {
        return this.enchantability;
    }

    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}