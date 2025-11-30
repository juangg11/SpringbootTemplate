package juan.rest.controller;

import juan.rest.dto.NewEmployeeDTO;
import juan.rest.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/private/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public List<NewEmployeeDTO> index() {
        return employeeService.getAll();
    }

    @GetMapping("/{dni}")
    public NewEmployeeDTO show(@PathVariable String dni) {
        return employeeService.getByDNI(dni);
    }

    @PostMapping
    public ResponseEntity<NewEmployeeDTO> store(@RequestBody NewEmployeeDTO employee) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.add(employee));
    }

    @PutMapping("/{dni}")
    public NewEmployeeDTO update(@RequestBody NewEmployeeDTO employeeData, @PathVariable String dni) {
        return employeeService.edit(employeeData, dni);
    }

    @DeleteMapping("/{dni}")
    public NewEmployeeDTO destroy(@PathVariable String dni) {
        return employeeService.delete(dni);
    }
}
