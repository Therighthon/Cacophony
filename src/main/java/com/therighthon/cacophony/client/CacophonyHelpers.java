package com.therighthon.cacophony.client;

import com.therighthon.cacophony.Cacophony;
import net.minecraft.resources.ResourceLocation;

import net.dries007.tfc.world.chunkdata.ForestType;

import static net.dries007.tfc.util.Helpers.*;

public class CacophonyHelpers
{
    /**
     * @return A {@link ResourceLocation} with the {@code tfc} namespace.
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
}
