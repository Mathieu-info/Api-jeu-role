package jeuderole.player.application;

public record CreatePlayerCommand(String pseudonym, String email, String password) {

    @Override
    public String toString() {
        return "CreatePlayerCommand[pseudonym=" + pseudonym + ", email=" + email + ", password=****]";
    }
}
