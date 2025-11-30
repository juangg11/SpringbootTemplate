package juan.rest.service;

import juan.rest.dto.NewUserDTO;
import juan.rest.model.User;
import juan.rest.repository.DepartmentJpaRepository;
import juan.rest.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserJpaRepository userJpaRepository;
    private final DepartmentJpaRepository departmentJpaRepository;

    public User add(NewUserDTO dto) {
        var result = userJpaRepository.findByEmail(dto.email());
        if (result.isPresent())
            throw new RuntimeException("Ya existe ese nombre de dpt " + dto.email());
        var nuevoUser = User.builder().email(dto.email()).password(dto.password()).build();

        if (dto.departmentIds() != null && !dto.departmentIds().isEmpty()) {
            var departamentosEncontrados = departmentJpaRepository.findAllById(dto.departmentIds());
            nuevoUser.getDepartments().addAll(departamentosEncontrados);
        }

        return userJpaRepository.save(nuevoUser);
    }
}