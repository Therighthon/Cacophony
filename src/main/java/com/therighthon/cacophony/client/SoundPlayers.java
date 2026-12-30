package com.therighthon.cacophony.client;

import com.therighthon.cacophony.CacophonyConfig;
import com.therighthon.cacophony.KoppenClimateClassification;
import com.therighthon.cacophony.PlantType;
import com.therighthon.cacophony.client.ranges.FreshWaterEmergentRanges;
import com.therighthon.cacophony.client.ranges.GrassRanges;
import com.therighthon.cacophony.client.ranges.LeavesRanges;
import com.therighthon.cacophony.client.ranges.RegistryRange;
import com.therighthon.cacophony.client.ranges.SaltMarshRanges;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;

import net.dries007.tfc.client.ClientHelpers;
import net.dries007.tfc.client.ClimateRenderCache;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.calendar.Calendars;
import net.dries007.tfc.util.climate.Climate;
import net.dries007.tfc.world.chunkdata.ChunkData;

public class SoundPlayers
{
    public static float WIND_NOISE_THRESHOLD = 0.22f;
    public static float STRONG_WIND_NOISE_THRESHOLD = 0.8f;

    public static void playPlantSound(BlockState state, Level level, BlockPos pos, RandomSource random)
    {
        // Wind sounds have a constant likelihood
        final float windSq = Climate.model(level).getWindVector(level, pos, Calendars.CLIENT.getCalendarTicks()).lengthSquared();
        final int rInt = random.nextInt(20);
        if (rInt == 0 && windSq > 0.06)
        {
            if ((CacophonyHelpers.isPlant(state, PlantType.FRESH_EMERGENT_PLANTS) || CacophonyHelpers.isPlant(state, PlantType.HALOPHYTE)) || CacophonyHelpers.isPlant(state, PlantType.TALL_GRASS))
            {
                if (windSq > STRONG_WIND_NOISE_THRESHOLD && random.nextInt(2) == 0)
                {
                    playLocalSound(level, pos, Sounds.WIND_IN_GRASS_STRONG, Mth.clampedMap(windSq, 0.07f, 0.2f, 0.05f, 0.7f), Mth.lerp(Mth.clamp(windSq, WIND_NOISE_THRESHOLD, STRONG_WIND_NOISE_THRESHOLD), 0.8f, 1.2f), false);
                }
                else
                {
                    playLocalSound(level, pos, Sounds.WIND_IN_GRASS, Mth.clampedMap(windSq, 0.07f, 0.2f, 0.05f, 0.7f), Mth.lerp(Mth.clamp(windSq, WIND_NOISE_THRESHOLD, STRONG_WIND_NOISE_THRESHOLD), 0.8f, 1.2f), false);
                }
            }
        }
        else
        {
            // If no wind sound, check blocks
            final RegistryRange[] ranges;
            if (rInt < 8 && (CacophonyHelpers.isPlant(state, PlantType.FRESH_EMERGENT_PLANTS) || CacophonyHelpers.isPlant(state, PlantType.FRESH_FLOATING_PLANTS)))
            {
                ranges = FreshWaterEmergentRanges.values();
            }
            else if ((CacophonyHelpers.isPlant(state, PlantType.TALL_GRASS) || CacophonyHelpers.isPlant(state, PlantType.DRY_PLANTS) || CacophonyHelpers.isPlant(state, PlantType.CACTI)))
            {
                ranges = GrassRanges.values();
            }
            else if (rInt < 8 && (CacophonyHelpers.isPlant(state, PlantType.HALOPHYTE)))
            {
                // Not using salty floating plants as those are also on beaches
                ranges = SaltMarshRanges.values();
            }
            else
            {
                return;
            }

            final DayTime dayTime = DayTime.getFuzzyDaytime(pos.getZ(), random);

            if (dayTime.shouldPlayRandomSound(random))
            {
                final RegistryRange species = getAnimalFromRanges(level, pos, random, dayTime, ranges);

                if (species != null)
                {
                    playLocalSound(level, pos, species.sound(), (1 - random.nextFloat() * species.getVolumeVariance()) * species.getConfiguredVolume());
                }
            }
        }
    }

    public static void playLeafSound(BlockState state, Level level, BlockPos pos, RandomSource random)
    {
        // Wind sounds have a constant likelihood
        final float windSq = Climate.model(level).getWindVector(level, pos, Calendars.CLIENT.getCalendarTicks()).lengthSquared();
        if (random.nextInt(20) == 0 && windSq > WIND_NOISE_THRESHOLD)
        {
            if (windSq > STRONG_WIND_NOISE_THRESHOLD && random.nextInt(2) == 0)
            {
                playLocalSound(level, pos, Sounds.LEAVES_IN_WIND_STRONG, Mth.clampedMap(windSq, 0.07f, 0.2f, 0.05f, 0.7f), Mth.lerp(Mth.clamp(windSq, WIND_NOISE_THRESHOLD, STRONG_WIND_NOISE_THRESHOLD), 0.8f, 1.2f), false);
            }
            else
            {
                playLocalSound(level, pos, Sounds.LEAVES_IN_WIND, Mth.clampedMap(windSq, 0.07f, 0.2f, 0.05f, 0.7f), Mth.lerp(Mth.clamp(windSq, WIND_NOISE_THRESHOLD, STRONG_WIND_NOISE_THRESHOLD), 0.8f, 1.2f), false);
            }
        }
        else
        {
            // If no wind sound, check daytime
            final DayTime time = DayTime.getFuzzyDaytime(pos.getZ(), random);

            if (time.shouldPlayRandomSound(random))
            {
                final RegistryRange species = getAnimalFromRanges(level, pos, random, time, LeavesRanges.values());

                if (species != null)
                {
                    playLocalSound(level, pos, species.sound(), (1 - random.nextFloat() * species.getVolumeVariance()) * species.getConfiguredVolume());
                }
            }
        }
    }

    public static void playSoundFromRange(BlockState state, Level level, BlockPos pos, RandomSource random, RegistryRange[] range)
    {
        // check daytime
        final DayTime time = DayTime.getFuzzyDaytime(pos.getZ(), random);

        if (time.shouldPlayRandomSound(random))
        {
            final RegistryRange species = getAnimalFromRanges(level, pos, random, time, range);

            if (species != null)
            {
                playLocalSound(level, pos, species.sound(), (1 - random.nextFloat() * species.getVolumeVariance()) * species.getConfiguredVolume());
            }
        }
    }

    @Nullable
    public static RegistryRange getAnimalFromRanges(Level level, BlockPos pos, RandomSource random, DayTime time, RegistryRange[] array)
    {
        ArrayList<RegistryRange> possibleSounds = new ArrayList<>(List.of());
        final long ticks = Calendars.CLIENT.getTicks();

        // Check time first since we already have that value
        for (RegistryRange species : array)
        {
            if (species.validDayTimes().contains(time))
            {
                // Check elevation
                if (pos.getY() > species.getMinElevation() && pos.getY() < species.getMaxElevation())
                {
                    if (species.isValidBiome(level.getBiome(pos)))
                    {
                        // Check time of year
                        final float timeOfYear = Calendars.CLIENT.getCalendarFractionOfYear();
                        final float start = species.startYearFraction();
                        final float end = species.endYearFraction();
                        if ((timeOfYear > start && timeOfYear < end) || (start > end && (timeOfYear < end || timeOfYear < start)))
                        {
                            // Check current weather
                            Biome.Precipitation precipitation = level.isRainingAt(pos) ? (ClimateRenderCache.INSTANCE.getTemperature() < 0 ? Biome.Precipitation.SNOW : Biome.Precipitation.RAIN) : Biome.Precipitation.NONE;

                            // And forest density
                            if (species.validWeathers().contains(precipitation) && species.isValidForest(ChunkData.get(level, pos).getForestType()))
                            {
                                // Finally, check climate
                                final float rain = ClimateRenderCache.INSTANCE.getRainfall();
                                final float temp = ClimateRenderCache.INSTANCE.getAverageTemperature();
                                final KoppenClimateClassification koppen = KoppenClimateClassification.classify(temp, rain);

                                for (KoppenClimateClassification k : species.validClimates())
                                {
                                    if (k.equals(koppen))
                                    {
                                        // Pack the list with multiple copies of animals with higher weighs right now
                                        final int weight = species.getNoisyWeight(ticks);
                                        for (int i = 0; i < weight; i++)
                                        {
                                            possibleSounds.add(species);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (possibleSounds.isEmpty())
           return null;

        final RegistryRange species = possibleSounds.get(random.nextInt(possibleSounds.size()));

        // Check probability
        if (species.shouldRandomlyCall(random))
        {
            // Check distance
            if (pos.distManhattan(ClientHelpers.getPlayer().blockPosition()) >= species.getMinDistance())
            {
                return species;
            }

        }

        return null;
    }

    public static void playLocalSound(Level level, BlockPos pos, RegistryObject<SoundEvent> sound)
    {
        playLocalSound(level, pos, sound, 0.33f, 1f, false);
    }

    public static void playLocalSound(Level level, BlockPos pos, RegistryObject<SoundEvent> sound, float volume)
    {
        playLocalSound(level, pos, sound, volume, 1f, false);
    }

    public static void playLocalSound(Level level, BlockPos pos, RegistryObject<SoundEvent> sound, float volume, float pitch, boolean distanceDelay)
    {
        level.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), sound.get(), SoundSource.AMBIENT, volume * CacophonyConfig.CLIENT.ambientSoundsScale.get().floatValue(), pitch, distanceDelay);
    }
}
