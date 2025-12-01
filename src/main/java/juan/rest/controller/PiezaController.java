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
@RequestMapping("api/private/pieza")
@RequiredArgsConstructor
@CrossOrigin(originPatterns = "[*]")

public class PiezaController {
    private final PiezaService piezaService;
    // private final DepartmentRepository departmentRepository;

    // Métodos
    // Endpoint GET /department

    @GetMapping
    public List<Pieza> index() {
        return piezaService.getAll();
    }

    @GetMapping("/{id}")
    public Pieza show(@PathVariable Long id) {
        return piezaService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Pieza> store(@RequestBody NewPiezaDTO pieza) {
        return ResponseEntity.status(HttpStatus.CREATED).body(piezaService.add(pieza));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Pieza> delete(@PathVariable Long id) {
        return ResponseEntity.of(piezaService.delete(id));
    }

    @PutMapping("/{id}")
    public Pieza edit(@RequestBody NewPiezaDTO piezaData, @PathVariable("id") Long piezaId) {
        return piezaService.edit(piezaData, piezaId);
    }
}
