package com.event.negotiator.controller;

import com.event.negotiator.model.User;
import com.event.negotiator.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        if (email == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email and password are required"));
        }

        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(password)) {
                return ResponseEntity.ok(user);
            }
        }

        return ResponseEntity.status(401).body(Map.of("message", "Invalid email or password"));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email is already registered"));
        }
        if (user.getAvatar() == null || user.getAvatar().isEmpty()) {
            user.setAvatar("https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?auto=format&fit=crop&q=80&w=200");
        }
        user.setIsAdmin(user.getEmail().equalsIgnoreCase("admin@negotiator.com"));
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestBody User userProfile) {
        Optional<User> userOpt = userRepository.findByEmail(userProfile.getEmail());
        if (!userOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        User existing = userOpt.get();
        existing.setName(userProfile.getName());
        existing.setPhone(userProfile.getPhone());
        existing.setAddress(userProfile.getAddress());
        existing.setAvatar(userProfile.getAvatar());
        User updated = userRepository.save(existing);
        return ResponseEntity.ok(updated);
    }
}
