package jeuderole.lobby.domain;

public record LobbyMember(PlayerId playerId, String pseudonym, SelectedHero hero) {

    public LobbyMember withHero(SelectedHero selected) {
        return new LobbyMember(playerId, pseudonym, selected);
    }

    public boolean hasSelectedHero() {
        return hero != null;
    }
}
