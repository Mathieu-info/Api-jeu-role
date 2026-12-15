package jeuderole.hero.domain.exception;

import jeuderole.hero.domain.HeroName;

public class AlreadyUsedHeroNameException extends HeroException {

    public AlreadyUsedHeroNameException(HeroName name) {
        super("The name [" + name.value() + "] is already used by another hero.");
    }
}
