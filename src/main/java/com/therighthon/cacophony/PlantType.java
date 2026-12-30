package com.therighthon.cacophony;

import java.util.List;
import net.minecraft.world.level.block.Block;

import net.dries007.tfc.common.blocks.plant.Plant;

public enum PlantType
{
    TALL_GRASS(List.of(Plant.BEACHGRASS, Plant.BLUEGRASS, Plant.BROMEGRASS, Plant.PAMPAS_GRASS, Plant.FOUNTAIN_GRASS, Plant.ORCHARD_GRASS, Plant.RYEGRASS, Plant.SCUTCH_GRASS, Plant.TIMOTHY_GRASS, Plant.RADDIA_GRASS, Plant.TALL_FESCUE_GRASS, Plant.SWITCHGRASS)),
    FRESH_EMERGENT_PLANTS(List.of(Plant.ARROWHEAD, Plant.BUR_REED, Plant.CATTAIL, Plant.MARIGOLD, Plant.PHRAGMITE, Plant.PICKERELWEED, Plant.WATER_TARO)),
    FRESH_FLOATING_PLANTS(List.of(Plant.WATER_LILY, Plant.LOTUS, Plant.GREEN_ALGAE, Plant.DUCKWEED, Plant.PISTIA, Plant.WATER_CANNA)),
    CACTI(List.of(Plant.BARREL_CACTUS, Plant.SAGUARO_PLANT, Plant.SAGUARO, Plant.SAGUARO_FRUIT)),
    HALOPHYTE(List.of(Plant.SEA_LAVENDER, Plant.SEA_PALM, Plant.CORDGRASS)),
    DRY_PLANTS(List.of(Plant.SAGEBRUSH, Plant.YUCCA, Plant.DEAD_BUSH));

    final List<Plant> plants;

    PlantType(List<Plant> plants)
    {
        this.plants = plants;
    }

    public List<Plant> getPlants()
    {
        return this.plants;
    }
}
