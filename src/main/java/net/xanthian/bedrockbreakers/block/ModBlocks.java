package net.xanthian.bedrockbreakers.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.xanthian.bedrockbreakers.Initialise;

import java.util.function.Function;

public class ModBlocks {

    public static final Block PURE_OBSIDIAN = registerBlock("pure_obsidian", Block::new);
    public static final Block PURE_OBSIDIAN_STAIRS = registerBlock("pure_obsidian_stairs", properties -> new StairBlock(PURE_OBSIDIAN.defaultBlockState(), properties));
    public static final Block PURE_OBSIDIAN_SLAB = registerBlock("pure_obsidian_slab", SlabBlock::new);
    public static final Block PURE_OBSIDIAN_WALL = registerBlock("pure_obsidian_wall", WallBlock::new);
    public static final Block PURE_BEDROCK = registerBlock("pure_bedrock", Block::new);
    public static final Block PURE_BEDROCK_STAIRS = registerBlock("pure_bedrock_stairs", properties -> new StairBlock(PURE_BEDROCK.defaultBlockState(), properties));
    public static final Block PURE_BEDROCK_SLAB = registerBlock("pure_bedrock_slab", SlabBlock::new);
    public static final Block PURE_BEDROCK_WALL = registerBlock("pure_bedrock_wall", WallBlock::new);

    // Loads this class, which registers the blocks above
    public static void registerBlocks() {
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory) {
        Identifier identifier = Identifier.fromNamespaceAndPath(Initialise.MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, identifier);
        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).requiresCorrectToolForDrops().pushReaction(PushReaction.IMMOVEABLE).setId(blockKey)));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, identifier);
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
        return block;
    }
}