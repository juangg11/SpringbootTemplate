package juan.rest.controller;

import juan.rest.dto.NewReparacionDTO;
import juan.rest.model.Reparacion;
import juan.rest.service.ReparacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("api/private/reparacion")
@RequiredArgsConstructor
public class ReparacionController {
    private final ReparacionService reparacionService;

    @GetMapping
    public List<Reparacion> index() {
        return reparacionService.getAll();
    }

    @GetMapping("/{id}")
    public Reparacion show(@PathVariable Long id) {
        return reparacionService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Reparacion> store(@Valid @RequestBody NewReparacionDTO newReparacionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reparacionService.add(newReparacionDTO));
    }

    @PutMapping("/{id}")
    public Reparacion update(@Valid @RequestBody NewReparacionDTO reparacionData, @PathVariable Long id) {
        return reparacionService.edit(reparacionData, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Reparacion> destroy(@PathVariable Long id) {
        return ResponseEntity.of(reparacionService.delete(id));
    }
}