package com.therighthon.cacophony.client.looping;

import com.therighthon.cacophony.client.Sounds;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.dries007.tfc.client.ClientHelpers;

public class LoopingSoundPlayer
{
    private final Minecraft minecraft;
    private @Nullable WindSoundInstance windSound;

    public LoopingSoundPlayer(final Minecraft minecraft)
    {
        this.minecraft = minecraft;
        this.windSound = null;
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (ClientHelpers.getLevel() != null && !Minecraft.getInstance().isPaused())
        {
            if (windSound == null)
            {
                this.windSound = new WindSoundInstance(Sounds.WIND_LOOP.get(), SoundSource.AMBIENT);
            }
            else if (!this.minecraft.getSoundManager().isActive(windSound))
            {
                this.minecraft.getSoundManager().queueTickingSound(windSound);
            }
        }
    }

}
