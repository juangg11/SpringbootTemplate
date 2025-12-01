package juan.rest.dto;

import juan.rest.model.Vehiculo;

public record NewVehiculoDTO(
        String marca,
        String modelo) {

    public static NewVehiculoDTO of(Vehiculo vehiculo) {
        return new NewVehiculoDTO(
                vehiculo.getMarca(),
                vehiculo.getModelo()
        );
    }
}
