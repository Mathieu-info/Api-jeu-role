package jeuderole.player.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jeuderole.player.api.dto.LoginRequest;
import jeuderole.player.api.dto.LoginResponse;
import jeuderole.player.application.LoginCommand;
import jeuderole.player.application.LoginUseCase;
import jeuderole.player.application.SessionOutput;

@Path("/sessions")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SessionResource {

    private final LoginUseCase loginUseCase;

    public SessionResource(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @POST
    public Response login(@NotNull @Valid LoginRequest request) {
        SessionOutput session = loginUseCase.execute(new LoginCommand(request.email(), request.password()));
        return Response.status(Response.Status.CREATED)
                .entity(new LoginResponse(session.playerId(), session.token()))
                .build();
    }
}
