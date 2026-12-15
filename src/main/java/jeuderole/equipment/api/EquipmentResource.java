package jeuderole.equipment.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import jeuderole.equipment.api.dto.EquipmentResponse;
import jeuderole.equipment.application.GetEquipmentCatalogUseCase;
import jeuderole.equipment.application.GetEquipmentQuery;
import jeuderole.equipment.application.GetEquipmentUseCase;

@Path("/equipment")
@Produces(MediaType.APPLICATION_JSON)
public class EquipmentResource {

    private final GetEquipmentCatalogUseCase getEquipmentCatalogUseCase;
    private final GetEquipmentUseCase getEquipmentUseCase;
    private final EquipmentResponseMapper responseMapper;

    public EquipmentResource(
            GetEquipmentCatalogUseCase getEquipmentCatalogUseCase,
            GetEquipmentUseCase getEquipmentUseCase,
            EquipmentResponseMapper responseMapper) {
        this.getEquipmentCatalogUseCase = getEquipmentCatalogUseCase;
        this.getEquipmentUseCase = getEquipmentUseCase;
        this.responseMapper = responseMapper;
    }

    @GET
    public Response getCatalog() {
        List<EquipmentResponse> catalog =
                getEquipmentCatalogUseCase.execute().stream().map(responseMapper::toResponse).toList();
        return Response.ok(catalog).build();
    }

    @GET
    @Path("{equipmentId}")
    public Response getEquipment(@PathParam("equipmentId") String equipmentId) {
        return Response.ok(
                        responseMapper.toResponse(
                                getEquipmentUseCase.execute(new GetEquipmentQuery(equipmentId))))
                .build();
    }
}
