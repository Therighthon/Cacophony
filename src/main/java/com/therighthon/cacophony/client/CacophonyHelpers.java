package com.therighthon.cacophony.client;

import com.therighthon.cacophony.BiomeType;
import com.therighthon.cacophony.Cacophony;
import com.therighthon.cacophony.PlantType;
import com.therighthon.cacophony.client.ranges.RegistryRange;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.blocks.plant.PlantBlock;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.registry.RegistryPlant;
import net.dries007.tfc.world.biome.BiomeExtension;
import net.dries007.tfc.world.chunkdata.ForestType;

import static net.dries007.tfc.util.Helpers.*;

public class CacophonyHelpers
{
    /**
     * @return A {@link ResourceLocation} with the {@code cacophony} namespace.
     */
    public static ResourceLocation identifier(String name)
    {
        return resourceLocation(Cacophony.MOD_ID, name);
    }

    public static boolean isValidForest(ForestType forest, int minForest, int maxForest)
    {
        final int density;
        switch (forest)
        {
            case NONE -> density = 0;
            case SPARSE -> density = 1;
            case EDGE -> density = 2;
            case NORMAL -> density = 3;
            case OLD_GROWTH -> density = 4;
            default -> density = 0;
        }

        return density >= minForest && density <= maxForest;
    }

    public static boolean isPlant(BlockState input, PlantType plantType)
    {
        boolean ret = false;
        for(Holder<Block> compare : plantType.getPlants())
        {
            ret |= Helpers.isBlock(input, compare.get());
        }
        return ret;
    }

    public static boolean isBiome(Holder<Biome> biome, TagKey<Biome> tag)
    {
        boolean ret = false;
        for (BiomeType bType : BiomeType.values())
        {
            if (bType.getTag().equals(tag))
            {
                for (ResourceKey<Biome> b : bType.getBiomes())
                {
                    ret |= biome.is(b);
                }
            }
            return ret;
        }
        return false;
    }

}
