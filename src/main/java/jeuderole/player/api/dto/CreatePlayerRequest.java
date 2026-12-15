package jeuderole.player.api.dto;

import jakarta.validation.constraints.NotNull;

public record CreatePlayerRequest(
        @NotNull String pseudonym, @NotNull String email, @NotNull String password) {

    @Override
    public String toString() {
        return "CreatePlayerRequest[pseudonym=" + pseudonym + ", email=" + email + ", password=****]";
    }
}
