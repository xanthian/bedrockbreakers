package net.xanthian.bedrockbreakers.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.xanthian.bedrockbreakers.item.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class BlockBehaviourMixin {

    /**
     * Nokko, Edited by Xanthian 2022
     **/

    @Unique
    final float effectiveHardness = 100.0F;
    @Unique
    final float effectiveHardness2 = 200.0F;

    @Inject(method = "getDestroyProgress", at = @At("HEAD"), cancellable = true)
    private void allowBedrockBreaking(BlockState state, Player player, BlockGetter level, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        ItemStack stackInHand = player.getItemInHand(InteractionHand.MAIN_HAND);
        boolean plated = stackInHand.getItem() == ModItems.BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND_BREAKER;

        if (plated || stackInHand.getItem() == ModItems.OBSIDIAN_INFUSED_DIAMOND_BREAKER) {
            if (state.getBlock() == Blocks.BEDROCK) {
                cir.setReturnValue(player.getDestroySpeed(state) / (plated ? effectiveHardness : effectiveHardness2));
            } else {
                cir.setReturnValue(0.0F);
            }
        }
    }
}