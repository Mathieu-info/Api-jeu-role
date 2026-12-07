package jeuderole.hero.domain.exception;

/**
 * DOMAINE — classe mère des règles d'affaires brisées de la fonctionnalité "héros".
 *
 * <p>Abstraite : on lance toujours une sous-classe qui NOMME la règle brisée. Elle ne connaît rien
 * de HTTP : c'est la couche API qui décide du code de réponse (voir HeroExceptionMapper).
 */
public abstract class HeroException extends RuntimeException {

    protected HeroException(String message) {
        super(message);
    }
}
