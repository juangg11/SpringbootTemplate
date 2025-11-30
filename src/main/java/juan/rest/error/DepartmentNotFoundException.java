package juan.rest.error;

public class DepartmentNotFoundException extends RuntimeException {
    public DepartmentNotFoundException(String message) {
        super(message);
    }
    public DepartmentNotFoundException(Long id) {
        super("No hay departamentos con ID=%d".formatted(id));
    }

    public DepartmentNotFoundException(){
        super("No hay departamentos con esos requisitos");
    }
}
