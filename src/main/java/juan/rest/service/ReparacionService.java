package juan.rest.service;

import juan.rest.dto.NewReparacionDTO;
import juan.rest.model.Reparacion;
import juan.rest.repository.PiezaJpaRepository;
import juan.rest.repository.ReparacionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReparacionService {
    private final ReparacionJpaRepository reparacionJpaRepository;
    private final PiezaJpaRepository piezaJpaRepository;

    public Reparacion add(NewReparacionDTO dto) {
        var nuevoReparacion = Reparacion.builder().fecha(dto.fecha()).coste(dto.coste()).build();

        if (dto.piezaIds() != null && !dto.piezaIds().isEmpty()) {
            var piezasEncontradas = piezaJpaRepository.findAllById(dto.piezaIds());
            nuevoReparacion.getPiezas().addAll(piezasEncontradas);
        }

        return reparacionJpaRepository.save(nuevoReparacion);
    }
}