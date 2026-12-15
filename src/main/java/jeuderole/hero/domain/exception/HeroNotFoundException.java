package jeuderole.hero.domain.exception;

import jeuderole.hero.domain.HeroId;


public class HeroNotFoundException extends HeroException {

    public HeroNotFoundException(HeroId id) {
        super("Hero with id " + id.value() + " not found.");
    }
}
