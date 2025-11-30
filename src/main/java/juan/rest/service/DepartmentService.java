package juan.rest.service;
import juan.rest.dto.NewEmployeeDTO;
import juan.rest.error.DepartmentNotFoundException;
import juan.rest.model.Department;
import juan.rest.repository.DepartmentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import juan.rest.dto.NewDepartmentDTO;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentJpaRepository departmentJpaRepository;

    public List<Department> getAll(){
        var result = departmentJpaRepository.findAll();
        if (result.isEmpty()) throw new DepartmentNotFoundException();
        return result;
    }

    public Department getById(Long id) {
        return departmentJpaRepository.findById(id).orElseThrow( () -> new DepartmentNotFoundException(id) );
    }

    public  Department add(NewDepartmentDTO dto){
        var result = departmentJpaRepository.findByName(dto.name());
        if (result!=null) throw new RuntimeException("Ya existe ese nombre de dpt " + dto.name());
        var nuevoDepartamento = Department.builder().name(dto.name()).phone(dto.phone()).email(dto.email()).build();
        return departmentJpaRepository.save(nuevoDepartamento);
    }

    public Department edit(NewDepartmentDTO dto, Long id) {
        return departmentJpaRepository.findById(id).map(department -> {
                    department.setName(dto.name());
                    department.setPhone(dto.phone());
                    department.setEmail(dto.email());
                    return departmentJpaRepository.save(department);
                }).orElseThrow(() -> new DepartmentNotFoundException(id));
    }

    public Optional<Department> delete(Long id){
        var result = departmentJpaRepository.findById(id);
        if (result.isEmpty()) throw new DepartmentNotFoundException(id);
        departmentJpaRepository.deleteById(id);
        return result;
    }

    public List<NewDepartmentDTO> getEmployeesById(Long id){
        var result = departmentJpaRepository.findEmployeesByDepartmentId(id);
        if (result.isEmpty()) throw new DepartmentNotFoundException(id);
        return result;
    }
}
