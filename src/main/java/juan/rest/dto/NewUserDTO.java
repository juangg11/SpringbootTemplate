package juan.rest.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

public record NewUserDTO(
        String name,
        @NotNull @Email String email,
        @NotNull @Size(min = 5) String password,
        List<Long> departmentIds) {
}
