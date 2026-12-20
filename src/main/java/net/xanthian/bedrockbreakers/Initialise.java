package net.xanthian.bedrockbreakers;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.xanthian.bedrockbreakers.block.ModBlocks;
import net.xanthian.bedrockbreakers.item.ModItems;

public class Initialise implements ModInitializer {

    public static final String MOD_ID = "bedrockbreakers";

    public static final ResourceKey<CreativeModeTab> CREATIVE_TAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(MOD_ID, "bedrockbreakers"));

    @Override
    public void onInitialize() {

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CREATIVE_TAB, FabricCreativeModeTab.builder()
                .icon(() -> new ItemStack(ModItems.OBSIDIAN_INFUSED_DIAMOND))
                .title(Component.translatable("bedrockbreakers.group.bedrockbreakers"))
                .displayItems((parameters, output) -> {
                    output.accept(ModBlocks.PURE_OBSIDIAN);
                    output.accept(ModItems.OBSIDIAN_INFUSED_DIAMOND);
                    output.accept(ModItems.OBSIDIAN_INFUSED_DIAMOND_BREAKER);
                    output.accept(ModBlocks.PURE_OBSIDIAN_SLAB);
                    output.accept(ModBlocks.PURE_OBSIDIAN_STAIRS);
                    output.accept(ModBlocks.PURE_OBSIDIAN_WALL);
                    output.accept(ModBlocks.PURE_BEDROCK);
                    output.accept(ModItems.BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND);
                    output.accept(ModItems.BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND_BREAKER);
                    output.accept(ModBlocks.PURE_BEDROCK_SLAB);
                    output.accept(ModBlocks.PURE_BEDROCK_STAIRS);
                    output.accept(ModBlocks.PURE_BEDROCK_WALL);
                })
                .build());

        ModItems.registerModItems();
        ModBlocks.registerBlocks();
    }
}