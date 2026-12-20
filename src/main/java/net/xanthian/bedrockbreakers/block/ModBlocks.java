package net.xanthian.bedrockbreakers.block;

import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.xanthian.bedrockbreakers.Initialise;

import java.util.function.Function;

public class ModBlocks {

    public static final Block PURE_OBSIDIAN = registerBlock("pure_obsidian", Block::new);
    public static final Block PURE_OBSIDIAN_STAIRS = registerBlock("pure_obsidian_stairs", settings -> new StairsBlock(PURE_OBSIDIAN.getDefaultState(), settings));
    public static final Block PURE_OBSIDIAN_SLAB = registerBlock("pure_obsidian_slab", SlabBlock::new);
    public static final Block PURE_OBSIDIAN_WALL = registerBlock("pure_obsidian_wall", WallBlock::new);
    public static final Block PURE_BEDROCK = registerBlock("pure_bedrock", Block::new);
    public static final Block PURE_BEDROCK_STAIRS = registerBlock("pure_bedrock_stairs", settings -> new StairsBlock(PURE_BEDROCK.getDefaultState(), settings));
    public static final Block PURE_BEDROCK_SLAB = registerBlock("pure_bedrock_slab", SlabBlock::new);
    public static final Block PURE_BEDROCK_WALL = registerBlock("pure_bedrock_wall", WallBlock::new);

    // Loads this class, which registers the blocks above
    public static void registerBlocks() {
    }

    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> factory) {
        Identifier identifier = Identifier.of(Initialise.MOD_ID, name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, identifier);
        Block block = Registry.register(Registries.BLOCK, blockKey, factory.apply(
                AbstractBlock.Settings.copy(Blocks.OBSIDIAN).requiresTool().pistonBehavior(PistonBehavior.BLOCK).registryKey(blockKey)));

        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, identifier);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey()));
        return block;
    }
}