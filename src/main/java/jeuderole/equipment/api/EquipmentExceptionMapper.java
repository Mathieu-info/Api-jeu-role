package jeuderole.equipment.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.equipment.domain.exception.EquipmentException;
import jeuderole.equipment.domain.exception.EquipmentNotFoundException;
import jeuderole.shared.api.ErrorResponses;


@Provider
public class EquipmentExceptionMapper implements ExceptionMapper<EquipmentException> {

    @Override
    public Response toResponse(EquipmentException exception) {
        if (exception instanceof EquipmentNotFoundException) {
            return ErrorResponses.of(404, "EQUIPMENT_NOT_FOUND", exception.getMessage());
        }
        return ErrorResponses.of(422, "INVALID_EQUIPMENT", exception.getMessage());
    }
}
