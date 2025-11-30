package juan.rest.service;

import juan.rest.error.DepartmentNotFoundException;
import juan.rest.error.EmployeeNotFoundException;
import juan.rest.dto.NewEmployeeDTO;
import juan.rest.model.Department;
import juan.rest.model.Employee;
import juan.rest.repository.DepartmentJpaRepository;
import juan.rest.repository.EmployeeJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeJpaRepository employeeJpaRepository;
    private final DepartmentJpaRepository departmentJpaRepository;
    private final PasswordEncoder passwordEncoder;

    public List<NewEmployeeDTO> getAll() {
        var result = employeeJpaRepository.findAll();
        if (result.isEmpty()) throw new EmployeeNotFoundException();
        return result.stream()
                .map(NewEmployeeDTO::of)
                .collect(Collectors.toList());
    }

    public NewEmployeeDTO getByDNI(String dni) {
        return employeeJpaRepository.findByDni(dni)
                .map(NewEmployeeDTO::of)
                .orElseThrow(() -> new EmployeeNotFoundException(dni));
    }

    public NewEmployeeDTO add(NewEmployeeDTO dto) {
        var exists = employeeJpaRepository.findByName(dto.name());
        if (exists.isPresent())
            throw new EmployeeNotFoundException("Ya existe el empleado " + dto.name());

        var department = departmentJpaRepository.findById(dto.id_department())
                .orElseThrow(() -> new EmployeeNotFoundException("Departamento no encontrado"));

        var employee = Employee.builder()
                .dni(dto.dni())
                .name(dto.name())
                .username(dto.username())
                .password(passwordEncoder.encode(dto.password()))
                .department(department)
                .build();

        employeeJpaRepository.save(employee);
        return NewEmployeeDTO.of(employee);
    }

    public NewEmployeeDTO edit(NewEmployeeDTO dto, String DNI) {
        return employeeJpaRepository.findByDni(DNI).map(employee -> {
            employee.setDni(dto.dni());
            employee.setName(dto.name());
            employee.setUsername(dto.username());
            employee.setPassword(passwordEncoder.encode(dto.password()));

            Department refDto = departmentJpaRepository.findById(dto.id_department())
                    .orElseThrow(() -> new DepartmentNotFoundException(dto.id_department()));
            employee.setDepartment(refDto);

            return NewEmployeeDTO.of(employeeJpaRepository.save(employee));
        }).orElseThrow(() -> new EmployeeNotFoundException());
    }


    public NewEmployeeDTO delete(String dni) {
        var result = employeeJpaRepository.findByDni(dni);
        if (result.isEmpty()) throw new EmployeeNotFoundException();
        employeeJpaRepository.deleteByDni(dni);
        return NewEmployeeDTO.of(result.get());
    }
}
