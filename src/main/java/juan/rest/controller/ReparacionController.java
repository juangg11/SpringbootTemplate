package juan.rest.controller;

import juan.rest.dto.NewReparacionDTO;
import juan.rest.model.Reparacion;
import juan.rest.service.ReparacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("api/private/reparacion")
@RequiredArgsConstructor
public class ReparacionController {
    private final ReparacionService reparacionService;

    @PostMapping
    public ResponseEntity<Reparacion> createReparacion(@Valid @RequestBody NewReparacionDTO newReparacionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reparacionService.add(newReparacionDTO));
    }
}