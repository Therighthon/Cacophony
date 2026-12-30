package com.therighthon.cacophony;

import com.therighthon.cacophony.client.CacophonyTags;
import com.therighthon.cacophony.client.Tags;
import java.util.List;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;

import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.world.biome.BiomeExtension;
import net.dries007.tfc.world.biome.TFCBiomes;

public enum BiomeType
{
    BEACH(Tags.Biomes.IS_BEACH, List.of(TFCBiomes.SHORE.key(), TFCBiomes.TIDAL_FLATS.key())),
    DEEP_OCEAN(Tags.Biomes.IS_DEEP_OCEAN, List.of(TFCBiomes.DEEP_OCEAN.key(), TFCBiomes.DEEP_OCEAN_TRENCH.key())),
    SHALLOW_OCEAN(Tags.Biomes.IS_SHALLOW_OCEAN, List.of(TFCBiomes.OCEAN.key(), TFCBiomes.OCEAN_REEF.key())),
    RIVER(Tags.Biomes.IS_RIVER, List.of(TFCBiomes.RIVER.key())),
    SURFACE_LAKE(CacophonyTags.Biomes.IS_SURFACE_LAKE, List.of(TFCBiomes.LAKE.key())),
    COASTAL_CLIFFS(CacophonyTags.Biomes.IS_CLIFFY_SHORE, List.of(TFCBiomes.OCEANIC_MOUNTAINS.key(), TFCBiomes.VOLCANIC_OCEANIC_MOUNTAINS.key(), TFCBiomes.VOLCANIC_OCEANIC_MOUNTAIN_LAKE.key(), TFCBiomes.OCEANIC_MOUNTAIN_LAKE.key())),
    OCEANIC_MOUNTAINS(CacophonyTags.Biomes.IS_OCEANIC_MOUNTAINS, List.of(TFCBiomes.OCEANIC_MOUNTAINS.key(), TFCBiomes.VOLCANIC_OCEANIC_MOUNTAINS.key(), TFCBiomes.VOLCANIC_OCEANIC_MOUNTAIN_LAKE.key(), TFCBiomes.OCEANIC_MOUNTAIN_LAKE.key())),
    ISOLATED_ISLAND(CacophonyTags.Biomes.IS_ISOLATED_ISLAND, List.of(TFCBiomes.VOLCANIC_OCEANIC_MOUNTAINS.key())),
    SALT_MARSH(CacophonyTags.Biomes.IS_SALT_MARSH, List.of(TFCBiomes.SALT_MARSH.key()));

    final List<ResourceKey<Biome>> biomes;
    final TagKey<Biome> tag;

    BiomeType(TagKey<Biome> tag, List<ResourceKey<Biome>> biomes)
    {
        this.biomes = biomes;
        this.tag = tag;
    }

    public List<ResourceKey<Biome>> getBiomes()
    {
        return this.biomes;
    }

    public TagKey<Biome> getTag()
    {
        return tag;
    }
}
