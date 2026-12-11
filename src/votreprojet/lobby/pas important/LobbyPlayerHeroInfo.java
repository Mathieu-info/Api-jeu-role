package lobbie.config.lobby.domain.pasImportant2;

// importer les classes Player et Hero

public class LobbyPlayerHeroInfo {
    private Player playerId;
    private Player pseudonym;
    private Hero hero;

    public LobbyPlayerHeroInfo(String playerId, String pseudonym, Hero hero) {
        this.playerId = playerId;
        this.pseudonym = pseudonym;
        this.hero = hero;
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getPseudonym() {
        return pseudonym;
    }

    public Hero getHero() {
        return hero;
    }

    public void setHero(Hero hero) {
        this.hero = hero;
    }
}