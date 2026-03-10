package com.alura.forohub.controller;

import com.alura.forohub.dto.UserRequestDTO;
import com.alura.forohub.dto.UserResponseDTO;
import com.alura.forohub.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> register(@RequestBody @Valid UserRequestDTO user){
        return ResponseEntity.ok(userService.register(user));
    }
}
