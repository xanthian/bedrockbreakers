package net.xanthian.bedrockbreakers.item.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public class ModBreakerItem extends PickaxeItem {
    public ModBreakerItem(ToolMaterial material) {
        super(material, new Settings().attributeModifiers(createAttributeModifiers(material, 1f, 1f)));
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        return state.getBlock() == Blocks.BEDROCK ? 1.0f : 0.0f;
    }

    // Breakers can only break Bedrock, this also covers instant-break blocks and creative mode
    @Override
    public boolean canMine(BlockState state, World world, BlockPos pos, PlayerEntity miner) {
        return state.getBlock() == Blocks.BEDROCK;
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
