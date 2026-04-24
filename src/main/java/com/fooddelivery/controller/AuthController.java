package com.fooddelivery.controller;

import com.fooddelivery.dto.RegisterDTO;
import com.fooddelivery.dto.AuthResponse;
import com.fooddelivery.dto.UserDTO;
import com.fooddelivery.entity.User;
import com.fooddelivery.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO dto) {
        User user = userService.registerUser(dto);
        AuthResponse response = new AuthResponse(
                null,
                user.getUserId(),
                user.getEmail(),
                user.getRole(),
                "User registered successfully"
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody RegisterDTO dto) {
        User user = userService.getUserByEmail(dto.getEmail());
        if (passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            AuthResponse response = new AuthResponse(
                    "jwt-token-" + user.getUserId(),
                    user.getUserId(),
                    user.getEmail(),
                    user.getRole(),
                    "Login successful"
            );
            return ResponseEntity.ok(response);
        }
        return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(userService.convertToDTO(user));
    }

    @PutMapping("/user/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO dto) {
        User user = userService.updateUser(id, dto);
        return ResponseEntity.ok(userService.convertToDTO(user));
    }
}
