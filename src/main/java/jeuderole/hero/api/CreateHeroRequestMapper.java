package jeuderole.hero.api;

import jeuderole.hero.api.dto.CreateHeroRequest;
import jeuderole.hero.application.CreateHeroCommand;

/** API — ÉTAPE 1-2 : traduit le DTO HTTP (+ l'en-tête Player) en commande. Simple traduction. */
public class CreateHeroRequestMapper {

    public CreateHeroCommand toCommand(String playerId, CreateHeroRequest request) {
        return new CreateHeroCommand(playerId, request.name(), request.heroClass());
    }
}
