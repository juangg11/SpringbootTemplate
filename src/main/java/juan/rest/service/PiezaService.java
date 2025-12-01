package juan.rest.service;
import juan.rest.dto.NewEmployeeDTO;
import juan.rest.error.DepartmentNotFoundException;
import juan.rest.model.Department;
import juan.rest.repository.DepartmentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import juan.rest.dto.NewDepartmentDTO;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PiezaService {
    private final PiezaJpaRepository piezaJpaRepository;

    public List<Pieza> getAll(){
        var result = piezaJpaRepository.findAll();
        if (result.isEmpty()) throw new PiezaNotFoundException();
        return result;
    }

    public Pieza getById(Long id) {
        return piezaJpaRepository.findById(id).orElseThrow( () -> new PiezaNotFoundException(id) );
    }

    public  Pieza add(NewPiezaDTO dto){
        var result = piezaJpaRepository.findByName(dto.nombre());
        if (result!=null) throw new RuntimeException("Ya existe ese nombre de pieza " + dto.nombre());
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

    public Optional<Pieza> delete(Long id){
        var result = piezaJpaRepository.findById(id);
        if (result.isEmpty()) throw new PiezaNotFoundException(id);
        piezaJpaRepository.deleteById(id);
        return result;
    }

    /* public List<Department> getByName(String name){
        var result = departmentJpaRepository.findByName(name);
        if (result.isEmpty()) throw new DepartmentNotFoundException(name);
        return result;
    } */
}
