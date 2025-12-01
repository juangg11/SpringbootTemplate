package juan.rest.repository;

import juan.rest.model.Pieza;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PiezaJpaRepository extends JpaRepository<Pieza, Long> {
    Optional<Pieza> findByNombre(String nombre);
}
