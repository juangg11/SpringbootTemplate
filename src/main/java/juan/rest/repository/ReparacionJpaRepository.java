package juan.rest.repository;

import juan.rest.model.Reparacion;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReparacionJpaRepository extends JpaRepository<Reparacion, Long> {
    Optional<Reparacion> findByFecha(String fecha);
}
