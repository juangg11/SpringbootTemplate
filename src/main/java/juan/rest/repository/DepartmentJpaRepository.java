package juan.rest.repository;
import juan.rest.dto.NewDepartmentDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import  juan.rest.model.Department;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepartmentJpaRepository extends JpaRepository<Department, Long> {
    Department findByName(String name);

    @Query("SELECT e.dni,e.name,e.username,e.password,e.department.id FROM Employee e JOIN Department d ON e.department.id = d.id WHERE d.id = :id")
    List<NewDepartmentDTO> findEmployeesByDepartmentId(@Param("id") Long id);
}
