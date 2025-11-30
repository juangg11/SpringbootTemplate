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
public class Department {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String phone;
    private String email;

    @ManyToMany(mappedBy = "departments")
    private Set<User> users = new HashSet<>();
}
