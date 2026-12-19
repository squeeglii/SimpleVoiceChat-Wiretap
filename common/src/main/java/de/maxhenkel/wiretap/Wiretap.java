package de.maxhenkel.wiretap;

import de.maxhenkel.configbuilder.ConfigBuilder;
import de.maxhenkel.wiretap.config.ServerConfig;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Path;
import java.util.function.Function;

public class Wiretap {

    public static final String MODID = "wiretap";
    public static final Identifier CONFIG_ID = Wiretap.id("wiretap-server.properties");
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public static ServerConfig SERVER_CONFIG;

    public static void finaliseInit(Function<Identifier, Path> configPathBuilder) {
        SERVER_CONFIG = ConfigBuilder.build(configPathBuilder.apply(CONFIG_ID), ServerConfig::new);
        LOGGER.info("Wiretap initialized");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
