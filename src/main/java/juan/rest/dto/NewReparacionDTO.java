package juan.rest.dto;

import java.util.List;

public record NewReparacionDTO(
                String fecha,
                float coste,
                List<Long> piezaIds) {
}
