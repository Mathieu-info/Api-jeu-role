package jeuderole.hero.application;

/** APPLICATION — la commande : données d'entrée de "Créer un héros", en types simples. */
public record CreateHeroCommand(String playerId, String name, String heroClass) {}
