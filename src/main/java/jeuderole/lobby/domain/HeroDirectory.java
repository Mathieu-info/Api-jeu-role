package jeuderole.lobby.domain;


public interface HeroDirectory {

    SelectableHero fetchSelectableHero(HeroId heroId, PlayerId playerId);
}
