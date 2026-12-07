package jeuderole.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;
import jeuderole.hero.HeroInstaller;

/**
 * DÉMARRAGE — "Composition root" : configuration commune du serveur, puis chaque fonctionnalité
 * s'installe. Plus tard : new CombatInstaller().install(resourceConfig); etc.
 */
public final class ApplicationContext {

    private ApplicationContext() {}

    public static ResourceConfig createResourceConfig() {
        // BV_SEND_ERROR_IN_RESPONSE : Jersey indique quel champ est invalide (sinon 400 sans corps).
        ResourceConfig resourceConfig =
                new ResourceConfig().property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        new HeroInstaller().install(resourceConfig);

        return resourceConfig;
    }
}
