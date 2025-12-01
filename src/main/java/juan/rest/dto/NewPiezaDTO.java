package juan.rest.dto;

import jakarta.validation.constraints.*;

public record NewPiezaDTO(
                @NotEmpty @Size(min = 2, max = 30) String nombre,
                // Esto no esta en la moodle pero es que tenia que buscarlo porque min no
                // funciona en float
                @DecimalMin(value = "0.0", inclusive = true) float coste) {
}
