package juan.rest.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.*;

@Getter
@Setter
@ToString

@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
public class Pieza {
    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private float coste;

    @ManyToMany(mappedBy = "piezas")
    private Set<Reparacion> reparaciones = new HashSet<>();
}
