package juan.rest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString

public class Reparacion {

    @Id
    @GeneratedValue
    private Long id;

    private String fecha;
    private float coste;

    @ManyToMany
    @JsonBackReference
    @JoinTable(name = "reparacion_pieza", joinColumns = @JoinColumn(name = "reparacion_id"), inverseJoinColumns = @JoinColumn(name = "pieza_id"))

    @Builder.Default
    private Set<Pieza> piezas = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "vehiculo_id")
    private Vehiculo vehiculo;
}
