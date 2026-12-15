package votreprojet.lobby.config;

import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;
import votreprojet.lobby.lobby.LobbyInstaller;
//import jeuderole.hero.HeroInstaller;
// import votreprojet.player.PlayerInstaller; // Décommentez lorsque vous aurez votre module Player

/**
 * DÉMARRAGE — COMPOSITION ROOT (Racine de composition) de l'application.
 *
 * <p>Son rôle est de créer le ResourceConfig de Jersey, d'activer la sérialisation JSON (Jackson),
 * d'instancier chaque module (Installer) et de les brancher ensemble s'ils partagent des API
 * publiques.
 *
 * <p>Appelée uniquement par {@link votreprojet.lobby.Main} au démarrage du serveur.
 */
public final class ApplicationContext {

    private ApplicationContext() {
        // Classe utilitaire de démarrage : pas d'instanciation.
    }

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig = new ResourceConfig().property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        // 1. Configuration globale HTTP / JSON (Jackson pour sérialiser/désérialiser les DTOs)
        resourceConfig.register(JacksonFeature.class);

        // 2. Instanciation des modules autonomes
        // PlayerInstaller playerInstaller = new PlayerInstaller();
        LobbyInstaller lobbyInstaller = new LobbyInstaller();

        // 3. Installation des routes et des mappers d'erreurs dans Jersey
        //new HeroInstaller().install(resourceConfig);
        // playerInstaller.install(resourceConfig);
        lobbyInstaller.install(resourceConfig);

        return resourceConfig;
    }
}
