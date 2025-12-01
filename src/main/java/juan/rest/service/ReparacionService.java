package juan.rest.service;

import juan.rest.dto.NewUserDTO;
import juan.rest.model.User;
import juan.rest.repository.DepartmentJpaRepository;
import juan.rest.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReparacionService {
    private final ReparacionJpaRepository reparacionJpaRepository;
    private final PiezaJpaRepository piezaJpaRepository;

    public Reparacion add(NewReparacionDTO dto) {
        var result = reparacionJpaRepository.findById(dto.id());
        if (result.isPresent())
            throw new RuntimeException("Ya existe esa reparacion " + dto.id());
        var nuevoReparacion = Reparacion.builder().fecha(dto.fecha()).coste(dto.coste()).build();

        if (dto.piezaIds() != null && !dto.piezaIds().isEmpty()) {
            var piezasEncontradas = piezaJpaRepository.findAllById(dto.piezaIds());
            nuevoReparacion.getPiezas().addAll(piezasEncontradas);
        }

        return reparacionJpaRepository.save(nuevoReparacion);
    }
}