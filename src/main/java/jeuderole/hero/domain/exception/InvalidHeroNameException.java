package jeuderole.hero.domain.exception;

/** DOMAINE — règle brisée : un nom de héros ne contient que des lettres et des espaces simples. */
public class InvalidHeroNameException extends HeroException {

    public InvalidHeroNameException(String name) {
        super("The name [" + name + "] contains illegal characters. Only letters and single spaces are allowed.");
    }
}
