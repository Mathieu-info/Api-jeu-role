package jeuderole.hero.infrastructure;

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
