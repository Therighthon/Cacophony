package com.therighthon.cacophony.client.ranges;

import com.therighthon.cacophony.CacophonyConfig;
import com.therighthon.cacophony.KoppenClimateClassification;
import com.therighthon.cacophony.client.CacophonyHelpers;
import com.therighthon.cacophony.client.DayTime;
import com.therighthon.cacophony.client.Noise1D;
import com.therighthon.cacophony.client.Sounds;
import java.util.List;
import java.util.Locale;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.registries.RegistryObject;

import net.dries007.tfc.world.chunkdata.ForestType;

public enum GrassRanges implements RegistryRange
{
    WESTERN_MEADOWLARK_WINTER(Sounds.WESTERN_MEADOWLARK, 9, new Noise1D(32000, 10, 300), List.of(DayTime.DAWN, DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CSB, KoppenClimateClassification.CSC, KoppenClimateClassification.CWB, KoppenClimateClassification.CWC, KoppenClimateClassification.CFC, KoppenClimateClassification.CFB), 0.75f, 0.25f, 60, 200, 0, 1, 18, 0.5f),
    WESTERN_MEADOWLARK_SUMMER(Sounds.WESTERN_MEADOWLARK, 9, new Noise1D(32001, 10, 300), List.of(DayTime.DAWN, DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DSA, KoppenClimateClassification.DSB, KoppenClimateClassification.DSC, KoppenClimateClassification.DWA, KoppenClimateClassification.DWB, KoppenClimateClassification.DWC, KoppenClimateClassification.DFA, KoppenClimateClassification.DFB, KoppenClimateClassification.DFC), 0.25f, 0.75f, 60, 200, 0, 1, 18, 0.5f),
    TWO_COLORED_OVAL_FROG(Sounds.TWO_COLORED_OVAL_FROG, 3, new Noise1D(32002, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE, Biome.Precipitation.RAIN), List.of(KoppenClimateClassification.CFA, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC), 0f, 1f, 60, 200, 0, 5, 6, 0.3f),
    SLENDER_HEATH_KATYDID(Sounds.SLENDER_HEATH_KATYDID, 1, new Noise1D(32003, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CSA, KoppenClimateClassification.CSB, KoppenClimateClassification.BSH, KoppenClimateClassification.BWH), 0.0833333333333333f, 0.666666666666667f, 60, 320, 0, 5, 0, 0.2f),
    MEDITERRANEAN_KATYDID(Sounds.MEDITERRANEAN_KATYDID, 1, new Noise1D(32004, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CSA, KoppenClimateClassification.CSC, KoppenClimateClassification.DSA, KoppenClimateClassification.DSB), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    BLACK_LEGGED_MEADOW_KATYDID(Sounds.BLACK_LEGGED_MEADOW_KATYDID, 1, new Noise1D(32005, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CFB, KoppenClimateClassification.CFC, KoppenClimateClassification.DFA, KoppenClimateClassification.DFB), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    SPOTTED_MEADOW_KATYDID(Sounds.SPOTTED_MEADOW_KATYDID, 1, new Noise1D(32006, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CWA, KoppenClimateClassification.CWB, KoppenClimateClassification.CWC, KoppenClimateClassification.DWA), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    EURASIAN_MEADOW_KATYDID(Sounds.EURASIAN_MEADOW_KATYDID, 1, new Noise1D(32007, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DFA, KoppenClimateClassification.DFB, KoppenClimateClassification.DFC, KoppenClimateClassification.DFD), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    STRAIGHT_LANCED_KATYDID(Sounds.STRAIGHT_LANCED_KATYDID, 1, new Noise1D(32008, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BSK, KoppenClimateClassification.CFC, KoppenClimateClassification.DFA), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    AFRICAN_MEADOW_KATYDID(Sounds.AFRICAN_MEADOW_KATYDID, 1, new Noise1D(32009, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CSA, KoppenClimateClassification.CSB, KoppenClimateClassification.AW, KoppenClimateClassification.AS, KoppenClimateClassification.BWK), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    DRUMMING_KATYDID(Sounds.DRUMMING_KATYDID, 1, new Noise1D(32010, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CSB, KoppenClimateClassification.CSC, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    BROAD_WINGED_BUSH_KATYDID(Sounds.BROAD_WINGED_BUSH_KATYDID, 1, new Noise1D(32011, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DFC, KoppenClimateClassification.DFB), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    CARIBBEAN_MEADOW_KATYDID(Sounds.CARIBBEAN_MEADOW_KATYDID, 1, new Noise1D(32012, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AF, KoppenClimateClassification.AM), 0f, 1f, 60, 320, 0, 5, 0, 0.2f),
    LEAF_LADYBIRD_CRICKET(Sounds.LEAF_LADYBIRD_CRICKET, 1, new Noise1D(32013, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AM, KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 60, 320, 0, 5, 0, 0.2f),
    TWO_SPOTTED_CRICKET(Sounds.TWO_SPOTTED_CRICKET, 1, new Noise1D(32014, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH, KoppenClimateClassification.BWK), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    STEPPE_CRICKET(Sounds.STEPPE_CRICKET, 1, new Noise1D(32015, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BSK, KoppenClimateClassification.DWB, KoppenClimateClassification.DWC, KoppenClimateClassification.DWD), 0.333333333333333f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    MONGOLIAN_CRICKET(Sounds.MONGOLIAN_CRICKET, 1, new Noise1D(32016, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BSK, KoppenClimateClassification.DWB, KoppenClimateClassification.DWC, KoppenClimateClassification.BWK), 0.166666666666667f, 0.666666666666667f, 60, 320, 0, 5, 0, 0.2f),
    COMMON_GREEN_GRASSHOPPER(Sounds.COMMON_GREEN_GRASSHOPPER, 1, new Noise1D(32017, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DFB, KoppenClimateClassification.DFA, KoppenClimateClassification.CFC), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    INDOMALAYAN_FIELD_CRICKET(Sounds.INDOMALAYAN_FIELD_CRICKET, 1, new Noise1D(32018, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AM, KoppenClimateClassification.AF), 0.25f, 0.666666666666667f, 60, 320, 0, 5, 0, 0.2f),
    SUMATRAN_BROWN_CRICKET(Sounds.SUMATRAN_BROWN_CRICKET, 1, new Noise1D(32019, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AF), 0.666666666666667f, 0.416666666666667f, 60, 320, 0, 5, 0, 0.2f),
    FIELD_CRICKET(Sounds.FIELD_CRICKET, 1, new Noise1D(32020, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CSB, KoppenClimateClassification.CSC, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC, KoppenClimateClassification.DFA), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    OCEANIC_FIELD_CRICKET(Sounds.OCEANIC_FIELD_CRICKET, 1, new Noise1D(32021, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AF), 0.0833333333333333f, 0.916666666666667f, 60, 320, 0, 5, 0, 0.2f),
    BROWN_SPOTTED_BUSH_CRICKET(Sounds.BROWN_SPOTTED_BUSH_CRICKET, 1, new Noise1D(32022, 10, 300), List.of(DayTime.DUSK, DayTime.DARK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DSA, KoppenClimateClassification.DSB, KoppenClimateClassification.DSC, KoppenClimateClassification.DSD), 0.166666666666667f, 0.833333333333333f, 60, 320, 0, 5, 0, 0.2f),
    BRONZY_SUNBIRD(Sounds.BRONZY_SUNBIRD, 5, new Noise1D(32023, 10, 300), List.of(DayTime.DAY, DayTime.DAWN, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 90, 320, 0, 5, 18, 0.5f),
    STREAKY_SEEDEATER(Sounds.STREAKY_SEEDEATER, 5, new Noise1D(32024, 10, 300), List.of(DayTime.DAY, DayTime.DUSK, DayTime.DAWN), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 85, 320, 0, 5, 18, 0.5f),
    GRACEFUL_PRINIA(Sounds.GRACEFUL_PRINIA, 5, new Noise1D(32025, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH), 0f, 1f, 60, 120, 0, 5, 18, 0.5f),
    GREATER_WHITETHROAT_SUMMER(Sounds.GREATER_WHITETHROAT, 3, new Noise1D(32026, 10, 300), List.of(DayTime.DAY, DayTime.DAWN, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BSK, KoppenClimateClassification.DFA, KoppenClimateClassification.CFC), 0.416666666666667f, 0.666666666666667f, 60, 320, 0, 5, 18, 0.5f),
    GREATER_WHITETHROAT_AUTUMN(Sounds.GREATER_WHITETHROAT, 3, new Noise1D(32027, 10, 300), List.of(DayTime.DAY, DayTime.DAWN, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH, KoppenClimateClassification.BSH), 0.666666666666667f, 0.833333333333333f, 60, 320, 0, 5, 18, 0.5f),
    GREATER_WHITETHROAT_WINTER(Sounds.GREATER_WHITETHROAT, 3, new Noise1D(32028, 10, 300), List.of(DayTime.DAY, DayTime.DAWN, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AW, KoppenClimateClassification.AS, KoppenClimateClassification.BSH), 0.833333333333333f, 0.333333333333333f, 60, 320, 0, 5, 18, 0.5f),
    GREATER_WHITETHROAT_SPRING(Sounds.GREATER_WHITETHROAT, 3, new Noise1D(32029, 10, 300), List.of(DayTime.DAY, DayTime.DAWN, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH, KoppenClimateClassification.BSH, KoppenClimateClassification.BWK), 0.166666666666667f, 0.333333333333333f, 60, 320, 0, 5, 18, 0.5f),
    COMMON_MYNA(Sounds.COMMON_MYNA, 3, new Noise1D(32030, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AW, KoppenClimateClassification.AS, KoppenClimateClassification.AM, KoppenClimateClassification.CWA, KoppenClimateClassification.CWB), 0f, 1f, 60, 200, 0, 2, 18, 0.5f),
    ASIAN_DESERT_WARBLER_SUMMER(Sounds.ASIAN_DESERT_WARBLER, 3, new Noise1D(32031, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWK), 0.25f, 0.75f, 60, 200, 0, 4, 18, 0.5f),
    ASIAN_DESERT_WARBLER_WINTER(Sounds.ASIAN_DESERT_WARBLER, 3, new Noise1D(32032, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH), 0.75f, 0.25f, 60, 200, 0, 4, 18, 0.5f),
    WHITE_WINGED_SNOWFINCH(Sounds.WHITE_WINGED_SNOWFINCH, 3, new Noise1D(32033, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.ET), 0f, 1f, 120, 320, 0, 4, 18, 0.5f),
    ASIAN_SHORT_TOED_LARK(Sounds.ASIAN_SHORT_TOED_LARK, 3, new Noise1D(32034, 10, 300), List.of(DayTime.DUSK, DayTime.DAWN), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWK, KoppenClimateClassification.BSK), 0f, 1f, 60, 200, 0, 4, 18, 0.5f),
    PERUVIAN_MEADOWLARK(Sounds.PERUVIAN_MEADOWLARK, 3, new Noise1D(32035, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH), 0f, 1f, 85, 300, 0, 2, 18, 0.5f),
    MEADOW_BUNTING(Sounds.MEADOW_BUNTING, 3, new Noise1D(32036, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DWA, KoppenClimateClassification.DWB, KoppenClimateClassification.CWC, KoppenClimateClassification.CWB, KoppenClimateClassification.CWA), 0f, 1f, 60, 200, 0, 2, 18, 0.5f),
    LONG_TAILED_MEADOWLARK(Sounds.LONG_TAILED_MEADOWLARK, 3, new Noise1D(32037, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWK, KoppenClimateClassification.BSK), 0f, 1f, 60, 200, 0, 2, 18, 0.5f),
    PATAGONIAN_SIERRA_FINCH(Sounds.PATAGONIAN_SIERRA_FINCH, 3, new Noise1D(32038, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DSD, KoppenClimateClassification.DWD, KoppenClimateClassification.DFD, KoppenClimateClassification.DWC, KoppenClimateClassification.DSC, KoppenClimateClassification.DFC), 0f, 1f, 110, 320, 0, 3, 18, 0.5f),
    NORTHERN_CARMINE_BEE_EATER_BREEDING(Sounds.NORTHERN_CARMINE_BEE_EATER, 3, new Noise1D(32039, 10, 300), List.of(DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BSH), 0f, 1f, 60, 200, 0, 4, 18, 0.5f),
    NORTHERN_CARMINE_BEE_EATER_NONBREEDING(Sounds.NORTHERN_CARMINE_BEE_EATER, 3, new Noise1D(32040, 10, 300), List.of(DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 60, 200, 0, 3, 18, 0.5f),
    AFRICAN_PARADISE_FLYCATCHER(Sounds.AFRICAN_PARADISE_FLYCATCHER, 3, new Noise1D(32041, 10, 300), List.of(DayTime.DAWN, DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AF, KoppenClimateClassification.AM, KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 60, 200, 1, 3, 18, 0.5f),
    EASTERN_MEADOWLARK(Sounds.EASTERN_MEADOWLARK, 3, new Noise1D(32042, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CFC, KoppenClimateClassification.CFB, KoppenClimateClassification.CFA, KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 60, 200, 0, 2, 18, 0.5f),
    BARN_SWALLOW_BREEDING(Sounds.BARN_SWALLOW, 3, new Noise1D(32043, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CFA, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC, KoppenClimateClassification.CSA, KoppenClimateClassification.CSB, KoppenClimateClassification.CSC, KoppenClimateClassification.CWA, KoppenClimateClassification.CWB, KoppenClimateClassification.CWC, KoppenClimateClassification.DSA, KoppenClimateClassification.DSB, KoppenClimateClassification.DSC, KoppenClimateClassification.DSD, KoppenClimateClassification.DWA, KoppenClimateClassification.DWB, KoppenClimateClassification.DWC, KoppenClimateClassification.DWD, KoppenClimateClassification.DFA, KoppenClimateClassification.DFB, KoppenClimateClassification.DFC, KoppenClimateClassification.DFD), 0.333333333333333f, 0.75f, 60, 200, 0, 2, 18, 0.5f),
    BARN_SWALLOW_NONBREEDING(Sounds.BARN_SWALLOW, 3, new Noise1D(32044, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CFA, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC, KoppenClimateClassification.CSA, KoppenClimateClassification.CSB, KoppenClimateClassification.CSC, KoppenClimateClassification.CWA, KoppenClimateClassification.CWB, KoppenClimateClassification.CWC, KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0.75f, 0.333333333333333f, 60, 200, 0, 2, 18, 0.5f),
    YELLOW_HEADED_BLACKBIRD_BREEDING(Sounds.YELLOW_HEADED_BLACKBIRD, 3, new Noise1D(32045, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWK, KoppenClimateClassification.BSK), 0.25f, 0.666666666666667f, 60, 200, 0, 2, 18, 0.5f),
    YELLOW_HEADED_BLACKBIRD_NONBREEDING(Sounds.YELLOW_HEADED_BLACKBIRD, 3, new Noise1D(32046, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.BWH, KoppenClimateClassification.BSH), 0.666666666666667f, 0.25f, 60, 200, 0, 2, 18, 0.5f),
    SONG_SPARROW_WINTER(Sounds.SONG_SPARROW, 3, new Noise1D(32047, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.CFA, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC, KoppenClimateClassification.BSH, KoppenClimateClassification.DFA), 0.666666666666667f, 0.25f, 60, 200, 0, 2, 18, 0.5f),
    SONG_SPARROW_SUMMER(Sounds.SONG_SPARROW, 3, new Noise1D(32048, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DFA, KoppenClimateClassification.DFB, KoppenClimateClassification.DFC, KoppenClimateClassification.BSK), 0.25f, 0.666666666666667f, 60, 200, 0, 2, 18, 0.5f),
    RUFOUS_COLLARED_SPARROW(Sounds.RUFOUS_COLLARED_SPARROW, 3, new Noise1D(32049, 10, 300), List.of(DayTime.DAWN, DayTime.DAY), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.AW, KoppenClimateClassification.AS), 0f, 1f, 80, 220, 0, 2, 18, 0.5f),
    COMMON_STARLING_BREEDING(Sounds.COMMON_STARLING, 3, new Noise1D(32050, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.ET, KoppenClimateClassification.DFC, KoppenClimateClassification.DFD, KoppenClimateClassification.DSC, KoppenClimateClassification.DSD), 0.333333333333333f, 0.666666666666667f, 60, 200, 0, 2, 18, 0.5f),
    COMMON_STARLING_RESIDENT(Sounds.COMMON_STARLING, 3, new Noise1D(32051, 10, 300), List.of(DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DFA, KoppenClimateClassification.DFB, KoppenClimateClassification.CFB, KoppenClimateClassification.CFC, KoppenClimateClassification.CSB, KoppenClimateClassification.CSC, KoppenClimateClassification.DSA, KoppenClimateClassification.DSB), 0f, 1f, 60, 200, 0, 2, 18, 0.5f),
    SNOW_BUNTING_SUMMER(Sounds.SNOW_BUNTING, 3, new Noise1D(32052, 10, 300), List.of(DayTime.DAWN, DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.ET, KoppenClimateClassification.EF, KoppenClimateClassification.DFC, KoppenClimateClassification.DFD, KoppenClimateClassification.DWC, KoppenClimateClassification.DWD), 0.333333333333333f, 0.75f, 60, 200, 0, 4, 18, 0.5f),
    SNOW_BUNTING_WINTER(Sounds.SNOW_BUNTING, 3, new Noise1D(32053, 10, 300), List.of(DayTime.DAWN, DayTime.DAY, DayTime.DUSK), List.of(Biome.Precipitation.NONE), List.of(KoppenClimateClassification.DFA, KoppenClimateClassification.DFB, KoppenClimateClassification.DFC, KoppenClimateClassification.DFD, KoppenClimateClassification.DWA, KoppenClimateClassification.DWB, KoppenClimateClassification.DWC, KoppenClimateClassification.DWD), 0.75f, 0.333333333333333f, 60, 200, 0, 4, 18, 0.5f);

    private final String serializedName;
    final RegistryObject<SoundEvent> sound;
    final List<DayTime> times;
    final List<Biome.Precipitation> weathers;
    final List<KoppenClimateClassification> climates;
    final float startYearFraction, endYearFraction, volumeVariance;
    final int minElevation, maxElevation, chance, minForest, maxForest, minDistance;
    final Noise1D weight;

    GrassRanges(RegistryObject<SoundEvent> sound, int chance, Noise1D weight, List<DayTime> times, List<Biome.Precipitation> weathers, List<KoppenClimateClassification> climates, float startYearFraction, float endYearFraction, int minElevation, int maxElevation, int minForest, int maxForest, int minDistance, float volumeVariance)
    {
        this.serializedName = name().toLowerCase(Locale.ROOT);
        this.sound = sound;
        this.chance = chance;
        this.weight = weight;
        this.times = times;
        this.weathers = weathers;
        this.climates = climates;
        this.startYearFraction = startYearFraction;
        this.endYearFraction = endYearFraction;
        this.minElevation = minElevation;
        this.maxElevation = maxElevation;
        this.minForest = minForest;
        this.maxForest = maxForest;
        this.minDistance = minDistance;
        this.volumeVariance = volumeVariance;
    }

    @Override
    public List<KoppenClimateClassification> validClimates()
    {
        return climates;
    }

    @Override
    public List<DayTime> validDayTimes()
    {
        return times;
    }

    @Override
    public List<Biome.Precipitation> validWeathers()
    {
        return weathers;
    }

    @Override
    public RegistryObject<SoundEvent> sound()
    {
        return sound;
    }

    @Override
    public float startYearFraction()
    {
        return startYearFraction;
    }

    @Override
    public float endYearFraction()
    {
        return endYearFraction;
    }

    @Override
    public int getMinElevation()
    {
        return minElevation;
    }

    @Override
    public int getMaxElevation()
    {
        return maxElevation;
    }

    @Override
    public boolean shouldRandomlyCall(RandomSource random)
    {
//        int val = CacophonyConfig.CLIENT.grassSoundRarities.getOrDefault(this, this::defaultRarity).get();
//        if (val == 0) return false;
//        return random.nextInt(val) == 0;
        return random.nextInt(getRarity()) == 0;
    }

    @Override
    public int defaultRarity()
    {
        return chance;
    }

    @Override
    public int getRarity()
    {
        return CacophonyConfig.CLIENT.grassSoundRarities.get(this).get();
    }

    @Override
    public float getConfiguredVolume()
    {
        return CacophonyConfig.CLIENT.grassSoundVolumes.get(this).get() / 100f;
    }

    @Override
    public int getNoisyWeight(long ticks)
    {
        return this.weight.discreteNoise(ticks);
    }

    @Override
    public String getSerializedName()
    {
        return serializedName;
    }

    @Override
    public boolean isValidForest(ForestType forest)
    {
        return CacophonyHelpers.isValidForest(forest, minForest, maxForest);
    }

    @Override
    public int getMinDistance()
    {
        return this.minDistance;
    }

    @Override
    public float getVolumeVariance()
    {
        return this.volumeVariance;
    }
}
