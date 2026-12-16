package de.maxhenkel.radio;

import de.maxhenkel.configbuilder.ConfigBuilder;
import de.maxhenkel.radio.config.ServerConfig;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Path;
import java.util.function.Function;

public class Radio {

    public static final String MODID = "radio";
    public static final Identifier CONFIG_ID = Identifier.fromNamespaceAndPath(MODID, "radio.properties");
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public static ServerConfig SERVER_CONFIG;

    public static void finaliseInit(Function<Identifier, Path> configPathBuilder) {
        SERVER_CONFIG = ConfigBuilder.build(configPathBuilder.apply(CONFIG_ID), ServerConfig::new);
        LOGGER.info("Simple Voice Chat Radio initialized");
    }

}
