package jeuderole.hero.domain.exception;

import jeuderole.hero.domain.HeroId;

/**
 * DOMAINE — aucun héros ne correspond à cette identité (ou il appartient à un autre joueur).
 *
 * <p>Elle hérite de HeroException ; elle a son PROPRE mapper (-> 404) : Jersey choisit toujours le
 * mapper le plus spécifique.
 */
public class HeroNotFoundException extends HeroException {

    public HeroNotFoundException(HeroId id) {
        super("Hero with id " + id.value() + " not found.");
    }
}
