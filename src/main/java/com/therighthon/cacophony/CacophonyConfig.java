package com.therighthon.cacophony;


import java.util.function.Function;
import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class CacophonyConfig
{
    public static void init() {}

    public static final CacophonyClientConfig CLIENT = register(CacophonyClientConfig::new, ConfigBuilder.ClientValue::new, "client");

    private static <C extends BaseConfig> C register(Function<ConfigBuilder, C> factory, ConfigBuilder.Factory value, String prefix)
    {
        final Pair<C, ForgeConfigSpec> pair = new ForgeConfigSpec.Builder()
            .configure(builder -> factory.apply(new ConfigBuilder(builder, value, prefix)));
        pair.getKey().updateSpec(pair.getValue());
        return pair.getKey();
    }
}
