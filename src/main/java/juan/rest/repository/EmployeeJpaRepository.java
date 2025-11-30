package juan.rest.repository;

import juan.rest.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface EmployeeJpaRepository extends JpaRepository<Employee, String> {
    Optional<Employee>findByDni(String DNI);
    Optional<Employee>findByName(String name);
    @Transactional
    void deleteByDni(String DNI);
    Optional<Employee> findFirstByUsername(String username);
}
