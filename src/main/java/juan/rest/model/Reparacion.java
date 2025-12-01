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
    @JoinTable(
        name = "reparacion_pieza",
        joinColumns = @JoinColumn(name = "reparacion_id"),
        inverseJoinColumns = @JoinColumn(name = "pieza_id")
    )

    @Builder.Default
    private Set<Pieza> piezas = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "vehiculo_id")
    private Vehiculo vehiculo;
}
