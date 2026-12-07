package jeuderole.hero.domain;

import java.util.regex.Pattern;
import jeuderole.hero.domain.exception.InvalidHeroNameException;
import jeuderole.hero.domain.exception.InvalidHeroNameLengthException;

/**
 * DOMAINE — OBJET-VALEUR : le nom d'un héros (ancien NomHeros).
 *
 * <p>Règles : 2 à 30 caractères ; lettres (accents permis) séparées par des espaces simples.
 *
 * <p>L'UNICITÉ du nom n'est PAS vérifiée ici : un objet-valeur ne connaît pas les autres héros.
 * Elle est vérifiée par HeroFactory, grâce au repository (fini la liste statique !).
 */
public record HeroName(String value) {

    private static final int MINIMUM_LENGTH = 2;
    private static final int MAXIMUM_LENGTH = 30;
    private static final Pattern LETTERS_AND_SINGLE_SPACES =
            Pattern.compile("^[A-Za-zÀ-ÖØ-öø-ÿ]+(?: [A-Za-zÀ-ÖØ-öø-ÿ]+)*$");

    public HeroName {
        if (value == null || value.length() < MINIMUM_LENGTH || value.length() > MAXIMUM_LENGTH) {
            throw new InvalidHeroNameLengthException(MINIMUM_LENGTH, MAXIMUM_LENGTH);
        }
        if (!LETTERS_AND_SINGLE_SPACES.matcher(value).matches()) {
            throw new InvalidHeroNameException(value);
        }
    }
}
