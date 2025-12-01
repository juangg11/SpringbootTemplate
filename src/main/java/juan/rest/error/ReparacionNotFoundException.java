package juan.rest.error;

public class ReparacionNotFoundException extends RuntimeException {
    public ReparacionNotFoundException(String message) {
        super(message);
    }
    public ReparacionNotFoundException(Long id) {
        super("No hay reparaciones con ese id " + id);
    }

    public ReparacionNotFoundException(){
        super("No hay reparaciones con esos requisitos");
    }
}
