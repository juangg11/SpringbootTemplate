package juan.rest.dto;

import java.util.List;
import jakarta.validation.constraints.*;

public record NewReparacionDTO(
        @NotEmpty String fecha,
        @Min(0) float coste,
        List<Long> piezaIds,
        @NotNull Long vehiculoId) {
}