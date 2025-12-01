package juan.rest.dto;

import jakarta.validation.constraints.*;

public record NewPiezaDTO(
        @NotEmpty @Size(min = 2, max = 30) String nombre,
        @Min(0) float coste) {
}
