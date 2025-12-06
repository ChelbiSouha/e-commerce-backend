package com.example.e_commerce.controller;

import com.example.e_commerce.DTO.AuthRequest;
import com.example.e_commerce.DTO.AuthResponse;
import com.example.e_commerce.model.User;
import com.example.e_commerce.service.UserService;
import com.example.e_commerce.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        String token = userService.login(req.getEmail(), req.getPassword());
        User user = userService.findByEmail(req.getEmail());

        return new AuthResponse(token, user.getId(), user.getEmail());
    }
    @PutMapping("/update/{userId}")
    public User updateProfile(
            @PathVariable String userId,
            @RequestBody User updatedUser
    ) {
        User existing = userService.findById(userId);
        existing.setFirstName(updatedUser.getFirstName());
        existing.setLastName(updatedUser.getLastName());
        existing.setEmail(updatedUser.getEmail());
        existing.setAddress(updatedUser.getAddress());
        return userService.save(existing);
    }
    @GetMapping("/me")
    public User getCurrentUser(@RequestHeader("Authorization") String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);

        String email = jwtUtil.extractEmail(token);

        User user = userService.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        return user;
    }




}
