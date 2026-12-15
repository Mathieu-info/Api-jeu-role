package jeuderole.game.domain;

import java.util.List;

public interface HeroGateway {

    /** Les héros entrent dans la partie qui vient d'être lancée. */
    void enterGame(GameId gameId, List<HeroId> heroIds);

    /** Fin de partie : les héros la quittent et récupèrent tous leurs points de vie. */
    void leaveGame(List<HeroId> heroIds);

    /** L'attaquant (qui doit appartenir à "requester") attaque la cible. Lève les erreurs du module héros. */
    AttackReport attack(PlayerId requester, HeroId attacker, HeroId target);

    /** La vue publique de ces héros, dans le même ordre. */
    List<HeroView> viewsOf(List<HeroId> heroIds);
}
