package juan.rest.controller;

import juan.rest.dto.NewDepartmentDTO;
import juan.rest.model.Department;

import juan.rest.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/private/department")
@RequiredArgsConstructor
@CrossOrigin(originPatterns = "[*]")

public class DepartmentController {
    private final DepartmentService departmentService;
    // private final DepartmentRepository departmentRepository;

    // Métodos
    // Endpoint GET /department

    @GetMapping
    public List<Department> index() {
        return departmentService.getAll();
    }

    @GetMapping("/{id}")
    public Department show(@PathVariable Long id) {
        return departmentService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Department> store(@RequestBody NewDepartmentDTO department) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.add(department));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Department> delete(@PathVariable Long id) {
        return ResponseEntity.of(departmentService.delete(id));
    }

    @PutMapping("/{id}")
    public Department edit(@RequestBody NewDepartmentDTO deptoData, @PathVariable("id") Long deptoId) {
        return departmentService.edit(deptoData, deptoId);
    }
}
