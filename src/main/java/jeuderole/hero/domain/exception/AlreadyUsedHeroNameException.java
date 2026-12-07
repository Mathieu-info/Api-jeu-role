package jeuderole.hero.domain.exception;

import jeuderole.hero.domain.HeroName;

/** DOMAINE — règle brisée : deux héros ne peuvent pas porter le même nom. */
public class AlreadyUsedHeroNameException extends HeroException {

    public AlreadyUsedHeroNameException(HeroName name) {
        super("The name [" + name.value() + "] is already used by another hero.");
    }
}
