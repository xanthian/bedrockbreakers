package net.xanthian.bedrockbreakers.item.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.item.TooltipType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class ModBreakerItem extends PickaxeItem {
    public ModBreakerItem(ToolMaterial material) {
        super(material, new Settings().attributeModifiers(createAttributeModifiers(material, 1f, 1f)));
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        return state.getBlock() == Blocks.BEDROCK ? 0.5f : 0.01f;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("tooltip.obsidianinfuseddiamond.breaker").formatted(Formatting.ITALIC, Formatting.RED));
    }

    @Override
    public int getEnchantability() {
        return 0;
    }
}
