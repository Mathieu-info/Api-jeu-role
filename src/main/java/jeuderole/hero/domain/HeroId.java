package jeuderole.hero.domain;

import java.util.Objects;
import java.util.UUID;

/** DOMAINE — OBJET-VALEUR : l'identité d'un héros (jamais confondue avec un PlayerId). */
public record HeroId(String value) {

    public HeroId {
        Objects.requireNonNull(value);
    }

    /** FACTORY METHOD : génère une NOUVELLE identité (appelée par HeroFactory). */
    public static HeroId generate() {
        return new HeroId(UUID.randomUUID().toString());
    }
}
