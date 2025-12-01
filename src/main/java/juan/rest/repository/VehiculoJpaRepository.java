package juan.rest.repository;

import juan.rest.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface VehiculoJpaRepository extends JpaRepository<Vehiculo, Long> {
    Optional<Vehiculo>findByMarca(String marca);
    Optional<Vehiculo>findByModelo(String modelo);
    @Transactional
    void deleteByMarca(String marca);
    Optional<Vehiculo> findFirstByModelo(String modelo);
}
