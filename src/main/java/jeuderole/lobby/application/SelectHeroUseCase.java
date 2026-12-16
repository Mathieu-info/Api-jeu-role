package jeuderole.lobby.application;

import jeuderole.lobby.domain.*;
import jeuderole.lobby.domain.exception.HeroInGameException;
import jeuderole.lobby.domain.exception.LobbyAccessDeniedException;

public class SelectHeroUseCase {

    private final LobbyRepository lobbyRepository;
    private final HeroDirectory heroDirectory;
    private final LobbyOutputMapper outputMapper;

    public SelectHeroUseCase(
            LobbyRepository lobbyRepository, HeroDirectory heroDirectory, LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.heroDirectory = heroDirectory;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(SelectHeroCommand command) {
        if (!command.playerId().equals(command.requesterId())) {
            throw new LobbyAccessDeniedException();
        }
        PlayerId player = new PlayerId(command.playerId());
        Lobby lobby = lobbyRepository.fetchById(new LobbyId(command.lobbyId()));

        SelectableHero hero = heroDirectory.fetchSelectableHero(new HeroId(command.heroId()), player);
        if (hero.inGame()) {
            throw new HeroInGameException();
        }
        lobby.selectHero(player, new SelectedHero(hero.id(), hero.name()));
        lobbyRepository.save(lobby);
        return outputMapper.toOutput(lobby);
    }
}
