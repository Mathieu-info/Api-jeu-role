package jeuderole.hero.application;

public record HeroOutput(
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
