package net.xanthian.bedrockbreakers.mixin;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.xanthian.bedrockbreakers.item.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.class)
public class AbstractBlockMixin {

    /**
     * Nokko, Edited by Xanthian 2022
     **/

    @Unique
    final float effectiveHardness = 100.0F;
    @Unique
    final float effectiveHardness2 = 200.0F;

    @Inject(method = "calcBlockBreakingDelta", at = @At("HEAD"), cancellable = true)
    private void allowBedrockBreaking(BlockState state, PlayerEntity player, BlockView world, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        ItemStack stackInHand = player.getStackInHand(Hand.MAIN_HAND);
        boolean plated = stackInHand.getItem() == ModItems.BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND_BREAKER;

        if (plated || stackInHand.getItem() == ModItems.OBSIDIAN_INFUSED_DIAMOND_BREAKER) {
            if (state.getBlock() == Blocks.BEDROCK) {
                cir.setReturnValue(player.getBlockBreakingSpeed(state) / (plated ? effectiveHardness : effectiveHardness2));
            } else {
                cir.setReturnValue(0.0F);
            }
        }
    }
}