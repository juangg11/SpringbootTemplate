package juan.rest.dto;

import juan.rest.model.Vehiculo;
import jakarta.validation.constraints.*;

public record NewVehiculoDTO(
        @NotEmpty String marca,
        @NotEmpty String modelo) {

    public static NewVehiculoDTO of(Vehiculo vehiculo) {
        return new NewVehiculoDTO(
                vehiculo.getMarca(),
                vehiculo.getModelo()
        );
    }
}
