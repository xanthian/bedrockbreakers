package net.xanthian.bedrockbreakers.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.xanthian.bedrockbreakers.Initialise;
import net.xanthian.bedrockbreakers.item.custom.ModBreakerItem;

import java.util.function.Function;

public class ModItems {

    public static final Item OBSIDIAN_INFUSED_DIAMOND = registerItem("obsidian_infused_diamond", properties -> new Item(properties.rarity(Rarity.UNCOMMON)));
    public static final Item BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND = registerItem("bedrock_plated_obsidian_infused_diamond", properties -> new Item(properties.rarity(Rarity.RARE)));
    public static final Item OBSIDIAN_INFUSED_DIAMOND_BREAKER = registerItem("obsidian_infused_diamond_breaker", properties -> new ModBreakerItem(2000, OBSIDIAN_INFUSED_DIAMOND, properties));
    public static final Item BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND_BREAKER = registerItem("bedrock_plated_obsidian_infused_diamond_breaker", properties -> new ModBreakerItem(4000, BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND, properties));

    // Loads this class, which registers the items above
    public static void registerModItems() {
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Initialise.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }
}