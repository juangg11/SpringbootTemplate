package juan.rest.error;

public class VehiculoNotFoundException extends RuntimeException {
    public VehiculoNotFoundException(String message) {
        super(message);
    }
    public VehiculoNotFoundException(Long id) {
        super("No hay vehiculos con ese id" + id);
    }

    public VehiculoNotFoundException(){
        super("No hay vehiculos con esos requisitos");
    }
}
