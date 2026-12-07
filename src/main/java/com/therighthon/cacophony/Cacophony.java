package com.therighthon.cacophony;

import com.mojang.logging.LogUtils;
import com.therighthon.cacophony.client.Sounds;
import com.therighthon.cacophony.client.looping.LoopingSoundPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

import static net.minecraftforge.common.MinecraftForge.*;
import static net.minecraftforge.fml.loading.FMLEnvironment.*;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(value = Cacophony.MOD_ID)
public final class Cacophony
{
    public static final String MOD_ID = "cacophony";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Cacophony()
    {
        if (dist == Dist.CLIENT)
        {
            final IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

            LOGGER.info("CACOPHONY CLIENT SETUP");
            EVENT_BUS.register(new LoopingSoundPlayer(Minecraft.getInstance()));
            Sounds.SOUNDS.register(bus);

            CacophonyConfig.init();
//            modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        }
    }

}
