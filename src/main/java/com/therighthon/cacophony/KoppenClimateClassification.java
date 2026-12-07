package com.therighthon.cacophony;

import java.util.Locale;
import net.minecraft.util.StringRepresentable;

// This exists because I want to be able to use the 1.21 spreadsheet to generate Ranges without having to modify text

public enum KoppenClimateClassification implements StringRepresentable
{
    AF,
    AM,
    AW,
    AS,
    BWH,
    BWK,
    BSH,
    BSK,
    CSA,
    CSB,
    CSC,
    CWA,
    CWB,
    CWC,
    CFA,
    CFB,
    CFC,
    DSA,
    DSB,
    DSC,
    DSD,
    DWA,
    DWB,
    DWC,
    DWD,
    DFA,
    DFB,
    DFC,
    DFD,
    ET,
    EF;

    // We don't have rainvar in 1.20, so we just order with different amounts of rainfall...
    // Xf = Highest rain
    // Xw = Moderate rain
    // Xs = Near-desert

    public static KoppenClimateClassification classify(float averageTemperature, float rainfall)
    {
        // Start with Group E
        // True Koppen: When none of the year is above freezing, temp var when avg = -17C ~= 17C
        if (averageTemperature < -17f + 0.006 * rainfall)
        {
            return EF;
        }
        // True Koppen: When summer temps don't exceed 10C, but this would be avg temp = -1C which would make for massive tundras
        else if (averageTemperature <= -12f)
        {
            return ET;
        }
        // Group B
        else if (rainfall < 75f)
        {
            if (averageTemperature > 18f)
            {
                return BWH;
            }
            else
            {
                return BWK;
            }
        }
        else if (rainfall < 150f)
        {
            if (averageTemperature > 18)
            {
                return BSH;
            }
            else
            {
                return BSK;
            }
        }
        // True Koppen: Group A, Lowest monthly temp > 18C, temp var when avg = 21C ~= 3C
        else if (averageTemperature > 21f)
        {
            // Aw and As are the same, so use Am as the higher rainfall category
            if (rainfall > 400f)
            {
                return AF;
            }
            else if (rainfall > 275f)
            {
                return AM;
            }
            else
            {
                return AS;
            }
        }
        // True Koppen: Group C, Lowest monthly temp > 0C, temp var when avg = 8C ~= 8C
        else if (averageTemperature > 8f)
        {
            if (averageTemperature > 17f)
            {
                if (rainfall > 400f)
                {
                    return CFA;
                }
                else if (rainfall > 275f)
                {
                    return CWA;
                }
                else
                {
                    return CSA;
                }
            }
            else if (averageTemperature > 12f)
            {
                if (rainfall > 400f)
                {
                    return CFB;
                }
                else if (rainfall > 275f)
                {
                    return CWB;
                }
                else
                {
                    return CSB;
                }
            }
            else
            {
                if (rainfall > 400f)
                {
                    return CFC;
                }
                else if (rainfall > 275f)
                {
                    return CWC;
                }
                else
                {
                    return CSC;
                }
            }

        }
        // Otherwise, has to be in Group D
        else if (averageTemperature > 3f)
        {
            if (rainfall > 400f)
            {
                return DFA;
            }
            else if (rainfall > 275f)
            {
                return DWA;
            }
            else
            {
                return DSA;
            }
        }
        else if (averageTemperature > -2f)
        {
            if (rainfall > 400f)
            {
                return DFB;
            }
            else if (rainfall > 275f)
            {
                return DWB;
            }
            else
            {
                return DSB;
            }
        }
        else if (averageTemperature > -8f)
        {
            if (rainfall > 400f)
            {
                return DFC;
            }
            else if (rainfall > 275f)
            {
                return DWC;
            }
            else
            {
                return DSC;
            }
        }
        else if (rainfall > 400f)
        {
            return DFD;
        }
        else if (rainfall > 275f)
        {
            return DWD;
        }
        else
        {
            return DSD;
        }
    }

    private final String name;

    private KoppenClimateClassification()
    {
        this.name = this.name().toLowerCase(Locale.ROOT);
    }

    public String getSerializedName()
    {
        return this.name;
    }
}