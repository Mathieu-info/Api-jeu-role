package jeuderole.lobby.application;

import jeuderole.lobby.domain.LobbyRepository;

import java.util.List;

public class ListLobbiesUseCase {

    private final LobbyRepository lobbyRepository;
    private final LobbyOutputMapper outputMapper;

    public ListLobbiesUseCase(LobbyRepository lobbyRepository, LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.outputMapper = outputMapper;
    }

    public List<LobbySummaryOutput> execute() {
        return lobbyRepository.findOpenLobbiesWithSeats().stream().map(outputMapper::toSummary).toList();
    }
}
