package com.therighthon.cacophony.client;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import net.dries007.tfc.util.Helpers;

import static net.dries007.tfc.util.Helpers.*;

// 1.20 Backport compat layer, again I just want to avoid having to change the registry ranges
public class Tags
{
    public static class Biomes
    {
        public static final TagKey<Biome> IS_BEACH = biomeTag("is_beach");
        public static final TagKey<Biome> IS_SHALLOW_OCEAN = biomeTag("is_shallow_ocean");
        public static final TagKey<Biome> IS_DEEP_OCEAN = biomeTag("is_deep_ocean");
        public static final TagKey<Biome> IS_RIVER = biomeTag("is_river");
    }

    private static TagKey<Block> blockTag(String name)
    {
        return TagKey.create(Registries.BLOCK, CacophonyHelpers.identifier(name));
    }

    private static TagKey<Biome> biomeTag(String name)
    {
        return TagKey.create(Registries.BIOME, CacophonyHelpers.identifier(name));
    }

    private static TagKey<Block> mcTag(String name)
    {
        return TagKey.create(Registries.BLOCK, resourceLocation("minecraft", name));
    }
}