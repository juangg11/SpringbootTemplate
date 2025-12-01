package juan.rest.service;

import juan.rest.dto.NewReparacionDTO;
import juan.rest.error.ReparacionNotFoundException;
import juan.rest.model.Reparacion;
import juan.rest.repository.PiezaJpaRepository;
import juan.rest.repository.ReparacionJpaRepository;
import juan.rest.repository.VehiculoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReparacionService {
    private final ReparacionJpaRepository reparacionJpaRepository;
    private final PiezaJpaRepository piezaJpaRepository;
    private final VehiculoJpaRepository vehiculoJpaRepository;

    public List<Reparacion> getAll() {
        var result = reparacionJpaRepository.findAll();
        if (result.isEmpty())
            throw new ReparacionNotFoundException();
        return result;
    }

    public Reparacion getById(Long id) {
        return reparacionJpaRepository.findById(id)
                .orElseThrow(() -> new ReparacionNotFoundException(id));
    }

    public Reparacion add(NewReparacionDTO dto) {
        var vehiculo = vehiculoJpaRepository.findById(dto.vehiculoId())
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));

        var nuevoReparacion = Reparacion.builder()
                .fecha(dto.fecha())
                .coste(dto.coste())
                .vehiculo(vehiculo)
                .build();

        if (dto.piezaIds() != null && !dto.piezaIds().isEmpty()) {
            var piezasEncontradas = piezaJpaRepository.findAllById(dto.piezaIds());
            nuevoReparacion.getPiezas().addAll(piezasEncontradas);
        }

        return reparacionJpaRepository.save(nuevoReparacion);
    }

    public Reparacion edit(NewReparacionDTO dto, Long id) {
        return reparacionJpaRepository.findById(id).map(reparacion -> {
            reparacion.setFecha(dto.fecha());
            reparacion.setCoste(dto.coste());

            if (dto.vehiculoId() != null) {
                var vehiculo = vehiculoJpaRepository.findById(dto.vehiculoId())
                        .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
                reparacion.setVehiculo(vehiculo);
            }

            if (dto.piezaIds() != null) {
                reparacion.getPiezas().clear();
                if (!dto.piezaIds().isEmpty()) {
                    var piezasEncontradas = piezaJpaRepository.findAllById(dto.piezaIds());
                    reparacion.getPiezas().addAll(piezasEncontradas);
                }
            }

            return reparacionJpaRepository.save(reparacion);
        }).orElseThrow(() -> new ReparacionNotFoundException(id));
    }

    public Optional<Reparacion> delete(Long id) {
        var result = reparacionJpaRepository.findById(id);
        if (result.isEmpty())
            throw new ReparacionNotFoundException(id);
        reparacionJpaRepository.deleteById(id);
        return result;
    }
}