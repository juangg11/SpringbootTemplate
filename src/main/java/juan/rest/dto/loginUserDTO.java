package juan.rest.dto;

import jakarta.validation.constraints.*;

public record loginUserDTO(
        @Email String email,
        @Size(min = 8, max = 30) String password) {
}