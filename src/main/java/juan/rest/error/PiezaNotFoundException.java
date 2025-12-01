package juan.rest.error;

public class PiezaNotFoundException extends RuntimeException {
    public PiezaNotFoundException(String message) {
        super(message);
    }
    public PiezaNotFoundException(Long id) {
        super("No hay piezas con ese id" + id);
    }

    public PiezaNotFoundException(){
        super("No hay piezas con esos requisitos");
    }
}
