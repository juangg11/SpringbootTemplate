package juan.rest.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

public record NewReparacionDTO(
        String fecha,
        float coste,
        List<Long> piezaIds) {
}
