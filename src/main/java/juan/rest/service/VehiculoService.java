package juan.rest.service;

import juan.rest.error.ReparacionNotFoundException;
import juan.rest.error.VehiculoNotFoundException;
import juan.rest.dto.NewVehiculoDTO;
import juan.rest.model.Reparacion;
import juan.rest.model.Vehiculo;
import juan.rest.repository.ReparacionJpaRepository;
import juan.rest.repository.VehiculoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoJpaRepository vehiculoJpaRepository;
    private final ReparacionJpaRepository reparacionJpaRepository;
    private final PasswordEncoder passwordEncoder;

    public List<NewVehiculoDTO> getAll() {
        var result = vehiculoJpaRepository.findAll();
        if (result.isEmpty()) throw new VehiculoNotFoundException();
        return result.stream()
                .map(NewVehiculoDTO::of)
                .collect(Collectors.toList());
    }

    public NewVehiculoDTO getById(Long id) {
        return vehiculoJpaRepository.findById(id)
                .map(NewVehiculoDTO::of)
                .orElseThrow(() -> new VehiculoNotFoundException(id));
    }

    public NewVehiculoDTO add(NewVehiculoDTO dto) {
        var exists = vehiculoJpaRepository.findByMarca(dto.marca());
        if (exists.isPresent())
            throw new VehiculoNotFoundException("Ya existe el vehiculo " + dto.marca());

        var department = departmentJpaRepository.findById(dto.id_department())
                .orElseThrow(() -> new VehiculoNotFoundException("Departamento no encontrado"));

        var vehiculo = Vehiculo.builder()
                .marca(dto.marca())
                .modelo(dto.modelo())
                .build();

        vehiculoJpaRepository.save(vehiculo);
        return NewVehiculoDTO.of(vehiculo);
    }

    public NewVehiculoDTO edit(NewVehiculoDTO dto, Long id) {
        return vehiculoJpaRepository.findById(id).map(vehiculo -> {
            vehiculo.setMarca(dto.marca());
            vehiculo.setModelo(dto.modelo());

            Reparacion refDto = reparacionJpaRepository.findById(dto.id_reparacion())
                    .orElseThrow(() -> new ReparacionNotFoundException(dto.id_reparacion()));
            vehiculo.setReparacion(refDto);

            return NewVehiculoDTO.of(vehiculoJpaRepository.save(vehiculo));
        }).orElseThrow(() -> new VehiculoNotFoundException());
    }


    public NewVehiculoDTO delete(Long id) {
        var result = vehiculoJpaRepository.findById(id);
        if (result.isEmpty()) throw new VehiculoNotFoundException();
        vehiculoJpaRepository.deleteById(id);
        return NewVehiculoDTO.of(result.get());
    }
}
