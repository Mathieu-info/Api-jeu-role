package jeuderole.hero.infrastructure;

/**
 * INFRASTRUCTURE — MODÈLE DE PERSISTANCE : la forme des données telle qu'elle est STOCKÉE.
 * Types simples seulement ; la classe du héros est stockée par le NOM de l'enum.
 */
public record HeroPersistenceModel(
        String id,
        String playerId,
        String name,
        String heroClass,
        int level,
        int experiencePoints,
        int currentHealth,
        int maxHealth,
        int currentMagic,
        int maxMagic) {}
