package juan.rest.controller;

import juan.rest.dto.NewVehiculoDTO;
import juan.rest.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/private/vehiculo")
@RequiredArgsConstructor
public class VehiculoController {
    private final VehiculoService vehiculoService;

    @GetMapping
    public List<NewVehiculoDTO> index() {
        return vehiculoService.getAll();
    }

    @GetMapping("/{id}")
    public NewVehiculoDTO show(@PathVariable Long id) {
        return vehiculoService.getById(id);
    }

    @PostMapping
    public ResponseEntity<NewVehiculoDTO> store(@RequestBody NewVehiculoDTO vehiculo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoService.add(vehiculo));
    }

    @PutMapping("/{id}")
    public NewVehiculoDTO update(@RequestBody NewVehiculoDTO vehiculoData, @PathVariable Long id) {
        return vehiculoService.edit(vehiculoData, id);
    }

    @DeleteMapping("/{id}")
    public NewVehiculoDTO destroy(@PathVariable Long id) {
        return vehiculoService.delete(id);
    }
}
