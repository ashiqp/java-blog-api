package com.palakkal.blogapi.users;

import com.palakkal.blogapi.users.dtos.CreateUserDTO;
import com.palakkal.blogapi.users.dtos.LoginUserDTO;
import com.palakkal.blogapi.users.dtos.UserResponseDTO;
import com.palakkal.blogapi.users.exceptions.ErrorResponse;
import com.palakkal.blogapi.users.exceptions.IncorrectPasswordException;
import com.palakkal.blogapi.users.exceptions.UserNotFound;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserService usersService;

    public UsersController(UsersServiceImpl usersServiceImpl) {
        this.usersService = usersServiceImpl;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody CreateUserDTO createUserDTO) {
        UserResponseDTO userResponseDTO = usersService.createUser(createUserDTO);
        return ResponseEntity
                .created(URI.create("/users/" + userResponseDTO.getId()))
                .body(userResponseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> loginUser(@RequestBody LoginUserDTO loginUserDTO) {
        UserResponseDTO userResponseDTO = usersService.loginUser(loginUserDTO);
        return ResponseEntity.ok(userResponseDTO);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFound userNotFound) {
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse(userNotFound.getMessage()));
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleUserNotFound(IllegalArgumentException exception) {
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse(exception.getMessage()));
    }

}
