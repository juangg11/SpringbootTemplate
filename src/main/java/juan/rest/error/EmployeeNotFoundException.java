package juan.rest.error;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String DNI) {
        super("No hay empleados con ese DNI" + DNI);
    }
    public EmployeeNotFoundException() {super("No hay empleados con ese resultado");}
}

