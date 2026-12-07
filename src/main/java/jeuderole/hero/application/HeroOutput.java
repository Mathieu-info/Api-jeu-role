package jeuderole.hero.application;

/** APPLICATION — la sortie des use cases, en types simples (l'API ne touche jamais au domaine). */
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
