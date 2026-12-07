package jeuderole.hero.application;

/** APPLICATION — la query : données d'entrée de "Consulter un héros" (lecture seule). */
public record GetHeroQuery(String heroId, String playerId) {}
