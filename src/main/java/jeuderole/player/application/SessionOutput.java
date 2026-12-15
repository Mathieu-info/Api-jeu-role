package jeuderole.player.application;

public record SessionOutput(String playerId, String token) {

    @Override
    public String toString() {
        return "SessionOutput[playerId=" + playerId + ", token=****]";
    }
}
