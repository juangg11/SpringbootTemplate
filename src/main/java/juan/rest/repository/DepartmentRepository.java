package juan.rest.repository;

import jakarta.annotation.PostConstruct;
import juan.rest.model.Department;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DepartmentRepository {

    private Map<Long, Department> Departments = new HashMap<>();

    @PostConstruct
    public void init() {
        var d = Department.builder().id(1L).name("Informatica").phone("98128391829").email("informatica@gmail.com").build();
        Departments.put(d.getId(), d);
    }

    public List<Department> getAll() {
        return List.copyOf(Departments.values());
    }

    public Department add(Department Department) {
        Departments.put(Department.getId(), Department);
        return Department;
    }

    public Optional<Department> edit(Long id, Department newValue) {
        return Optional.ofNullable(Departments.computeIfPresent(id, (Long k, Department v) -> {
            v.setName(newValue.getName());
            v.setPhone(newValue.getPhone());
            v.setEmail(newValue.getEmail());
            return v;
        }));
    }

    public Optional<Department> delete(Long id) {
        return Optional.ofNullable(Departments.remove(id));
    }
}
