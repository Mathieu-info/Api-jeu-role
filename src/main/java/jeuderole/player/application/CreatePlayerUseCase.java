package jeuderole.player.application;

import jeuderole.player.domain.Player;
import jeuderole.player.domain.PlayerFactory;
import jeuderole.player.domain.PlayerRepository;


public class CreatePlayerUseCase {

    private final PlayerFactory playerFactory;
    private final PlayerRepository playerRepository;
    private final PlayerOutputMapper outputMapper;

    public CreatePlayerUseCase(
            PlayerFactory playerFactory,
            PlayerRepository playerRepository,
            PlayerOutputMapper outputMapper) {
        this.playerFactory = playerFactory;
        this.playerRepository = playerRepository;
        this.outputMapper = outputMapper;
    }

    public PlayerOutput execute(CreatePlayerCommand command) {
        // ÉTAPE J1-4 — la factory valide les formats, l'unicité, et hache le mot de passe.
        Player player = playerFactory.create(command.pseudonym(), command.email(), command.password());
        // ÉTAPE J1-5 — sauvegarde via le port.
        playerRepository.save(player);
        return outputMapper.toOutput(player);
    }
}
