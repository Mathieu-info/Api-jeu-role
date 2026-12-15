package jeuderole.hero.api;

import jeuderole.hero.api.dto.CreateHeroRequest;
import jeuderole.hero.application.CreateHeroCommand;

public class CreateHeroRequestMapper {

    public CreateHeroCommand toCommand(String playerId, CreateHeroRequest request) {
        return new CreateHeroCommand(playerId, request.name(), request.heroClass());
    }
}
