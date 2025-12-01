package juan.rest.model;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Pieza {
    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private float coste;

    @ManyToMany(mappedBy = "piezas")
    @JsonIgnore
    private Set<Reparacion> reparaciones = new HashSet<>();
}
