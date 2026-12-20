package net.xanthian.bedrockbreakers.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.xanthian.bedrockbreakers.Initialise;
import net.xanthian.bedrockbreakers.item.custom.ModBreakerItem;

import java.util.function.Function;

public class ModItems {

    public static final Item OBSIDIAN_INFUSED_DIAMOND = registerItem("obsidian_infused_diamond", settings -> new Item(settings.rarity(Rarity.UNCOMMON)));
    public static final Item BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND = registerItem("bedrock_plated_obsidian_infused_diamond", settings -> new Item(settings.rarity(Rarity.RARE)));
    public static final Item OBSIDIAN_INFUSED_DIAMOND_BREAKER = registerItem("obsidian_infused_diamond_breaker", settings -> new ModBreakerItem(2000, OBSIDIAN_INFUSED_DIAMOND, settings));
    public static final Item BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND_BREAKER = registerItem("bedrock_plated_obsidian_infused_diamond_breaker", settings -> new ModBreakerItem(4000, BEDROCK_PLATED_OBSIDIAN_INFUSED_DIAMOND, settings));

    // Loads this class, which registers the items above
    public static void registerModItems() {
    }

    private static Item registerItem(String name, Function<Item.Settings, Item> factory) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Initialise.MOD_ID, name));
        return Registry.register(Registries.ITEM, key, factory.apply(new Item.Settings().registryKey(key)));
    }
}