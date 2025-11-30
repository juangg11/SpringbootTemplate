package juan.rest.controller;

import juan.rest.dto.NewUserDTO;
import juan.rest.model.User;
import juan.rest.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/private/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody NewUserDTO newUserDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.add(newUserDTO));
    }
}