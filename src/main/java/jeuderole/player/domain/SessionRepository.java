package jeuderole.player.domain;

public interface SessionRepository {

    void save(Session session);

    Session fetchByToken(SessionToken token);
}
