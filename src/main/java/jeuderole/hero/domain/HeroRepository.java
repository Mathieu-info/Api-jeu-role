package jeuderole.hero.domain;

/**
 * DOMAINE — REPOSITORY (port de sortie) : se comporte comme une COLLECTION de héros.
 *
 * <p>Déclaré ICI, implémenté par l'infrastructure (inversion des dépendances).
 *
 * <p>fetchBy... : retourne l'objet ou LANCE HeroNotFoundException. existsBy... : répond oui/non.
 */
public interface HeroRepository {

    void save(Hero hero);

    /** CONTRAT : toute implémentation DOIT lancer HeroNotFoundException si l'id est inconnu. */
    Hero fetchById(HeroId id);

    boolean existsByName(HeroName name);
}
