package com.therighthon.cacophony;

import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;

import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.plant.Plant;

public enum PlantType
{
    TALL_GRASS(List.of(plant(Plant.BEACHGRASS), plant(Plant.BLUEGRASS), plant(Plant.BROMEGRASS), plant(Plant.PAMPAS_GRASS), plant(Plant.FOUNTAIN_GRASS), plant(Plant.ORCHARD_GRASS), plant(Plant.RYEGRASS), plant(Plant.SCUTCH_GRASS), plant(Plant.TIMOTHY_GRASS), plant(Plant.RADDIA_GRASS), plant(Plant.TALL_FESCUE_GRASS), plant(Plant.SWITCHGRASS))),
    FRESH_EMERGENT_PLANTS(List.of(plant(Plant.ARROWHEAD), plant(Plant.BUR_REED), plant(Plant.CATTAIL), plant(Plant.MARIGOLD), plant(Plant.PHRAGMITE), plant(Plant.PICKERELWEED), plant(Plant.WATER_TARO))),
    FRESH_FLOATING_PLANTS(List.of(plant(Plant.WATER_LILY), plant(Plant.LOTUS), plant(Plant.GREEN_ALGAE), plant(Plant.DUCKWEED), plant(Plant.PISTIA), plant(Plant.WATER_CANNA))),
    CACTI(List.of(plant(Plant.BARREL_CACTUS), plant(Plant.SAGUARO_PLANT), plant(Plant.SAGUARO), plant(Plant.SAGUARO_FRUIT))),
    HALOPHYTE(List.of(plant(Plant.SEA_LAVENDER), plant(Plant.SEA_PALM), plant(Plant.CORDGRASS))),
    DRY_PLANTS(List.of(plant(Plant.SAGEBRUSH), plant(Plant.YUCCA), plant(Plant.DEAD_BUSH)));

    final List<Holder<Block>> plants;

    PlantType(List<Holder<Block>> plants)
    {
        this.plants = plants;
    }

    public List<Holder<Block>> getPlants()
    {
        return this.plants;
    }

    private static Holder<Block> plant(Plant plant)
    {
        return Holder.direct(TFCBlocks.PLANTS.get(plant).get());
    }
}
