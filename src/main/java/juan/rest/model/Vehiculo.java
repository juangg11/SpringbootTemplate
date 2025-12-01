package juan.rest.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString

@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
public class Vehiculo {
    @Id
    @GeneratedValue
    private Long id;
    private String marca;
    private String modelo;

    @OneToMany(mappedBy = "vehiculo")
    @Builder.Default
    private Set<Reparacion> reparaciones = new HashSet<>();
}
