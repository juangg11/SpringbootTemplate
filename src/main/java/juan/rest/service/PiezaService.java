package juan.rest.service;

import juan.rest.dto.NewPiezaDTO;
import juan.rest.error.PiezaNotFoundException;
import juan.rest.model.Pieza;
import juan.rest.repository.PiezaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PiezaService {
    private final PiezaJpaRepository piezaJpaRepository;

    public List<Pieza> getAll() {
        var result = piezaJpaRepository.findAll();
        if (result.isEmpty())
            throw new PiezaNotFoundException();
        return result;
    }

    public Pieza getById(Long id) {
        return piezaJpaRepository.findById(id).orElseThrow(() -> new PiezaNotFoundException(id));
    }

    public Pieza add(NewPiezaDTO dto) {
        var result = piezaJpaRepository.findByNombre(dto.nombre());
        if (result.isPresent())
            throw new RuntimeException("Ya existe ese nombre de pieza " + dto.nombre());
        var nuevaPieza = Pieza.builder().nombre(dto.nombre()).coste(dto.coste()).build();
        return piezaJpaRepository.save(nuevaPieza);
    }

    public Pieza edit(NewPiezaDTO dto, Long id) {
        return piezaJpaRepository.findById(id).map(pieza -> {
            pieza.setNombre(dto.nombre());
            pieza.setCoste(dto.coste());
            return piezaJpaRepository.save(pieza);
        }).orElseThrow(() -> new PiezaNotFoundException(id));
    }

    public Optional<Pieza> delete(Long id) {
        var result = piezaJpaRepository.findById(id);
        if (result.isEmpty())
            throw new PiezaNotFoundException(id);
        piezaJpaRepository.deleteById(id);
        return result;
    }

    /*
     * public List<Department> getByName(String name){
     * var result = departmentJpaRepository.findByName(name);
     * if (result.isEmpty()) throw new DepartmentNotFoundException(name);
     * return result;
     * }
     */
}
