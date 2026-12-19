package net.xanthian.bedrockbreakers.block;

import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.xanthian.bedrockbreakers.Initialise;

public class ModBlocks {

    public static final Block PURE_OBSIDIAN = new Block(AbstractBlock.Settings.copy(Blocks.OBSIDIAN).pistonBehavior(PistonBehavior.BLOCK));
    public static final StairsBlock PURE_OBSIDIAN_STAIRS = new StairsBlock(ModBlocks.PURE_OBSIDIAN.getDefaultState(), AbstractBlock.Settings.copy(ModBlocks.PURE_OBSIDIAN).requiresTool().pistonBehavior(PistonBehavior.BLOCK));
    public static final SlabBlock PURE_OBSIDIAN_SLAB = new SlabBlock(AbstractBlock.Settings.copy(ModBlocks.PURE_OBSIDIAN).requiresTool().pistonBehavior(PistonBehavior.BLOCK));
    public static final WallBlock PURE_OBSIDIAN_WALL = new WallBlock(AbstractBlock.Settings.copy(ModBlocks.PURE_OBSIDIAN).requiresTool().pistonBehavior(PistonBehavior.BLOCK));
    public static final Block PURE_BEDROCK = new Block(AbstractBlock.Settings.copy(Blocks.OBSIDIAN).pistonBehavior(PistonBehavior.BLOCK));
    public static final StairsBlock PURE_BEDROCK_STAIRS = new StairsBlock(ModBlocks.PURE_BEDROCK.getDefaultState(), AbstractBlock.Settings.copy(ModBlocks.PURE_BEDROCK).requiresTool().pistonBehavior(PistonBehavior.BLOCK));
    public static final SlabBlock PURE_BEDROCK_SLAB = new SlabBlock(AbstractBlock.Settings.copy(ModBlocks.PURE_BEDROCK).requiresTool().pistonBehavior(PistonBehavior.BLOCK));
    public static final WallBlock PURE_BEDROCK_WALL = new WallBlock(AbstractBlock.Settings.copy(ModBlocks.PURE_BEDROCK).requiresTool().pistonBehavior(PistonBehavior.BLOCK));

    public static void registerBlocks() {
        registerBlock("pure_obsidian", PURE_OBSIDIAN);
        registerBlock("pure_obsidian_stairs", PURE_OBSIDIAN_STAIRS);
        registerBlock("pure_obsidian_slab", PURE_OBSIDIAN_SLAB);
        registerBlock("pure_obsidian_wall", PURE_OBSIDIAN_WALL);
        registerBlock("pure_bedrock", PURE_BEDROCK);
        registerBlock("pure_bedrock_stairs", PURE_BEDROCK_STAIRS);
        registerBlock("pure_bedrock_slab", PURE_BEDROCK_SLAB);
        registerBlock("pure_bedrock_wall", PURE_BEDROCK_WALL);
    }

    private static void registerBlock(String Id, Block block) {
        Identifier identifier = new Identifier(Initialise.MOD_ID, Id.toLowerCase());
        Registry.register(Registries.BLOCK, identifier, block);
        Registry.register(Registries.ITEM, identifier, new BlockItem(block, new Item.Settings()));
    }
}