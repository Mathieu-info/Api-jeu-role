package jeuderole.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;
import jeuderole.hero.HeroInstaller;

public final class ApplicationContext {

    private ApplicationContext() {}

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig =
                new ResourceConfig().property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        new HeroInstaller().install(resourceConfig);

        return resourceConfig;
    }
}
