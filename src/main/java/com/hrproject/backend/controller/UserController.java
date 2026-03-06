package com.hrproject.backend.controller;

import com.hrproject.backend.entity.User;
import com.hrproject.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    // POST /register
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        User saved = userService.registerUser(user);
        return ResponseEntity.ok(saved);
    }

    // POST /login
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        Optional<User> userOpt = userService.loginUser(username, password);

        Map<String, String> response = new HashMap<>();
        if (userOpt.isPresent()) {
            response.put("role", userOpt.get().getRole());
            response.put("username", userOpt.get().getUsername());
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "User not found, please register");
            return ResponseEntity.status(401).body(response);
        }
    }

    // GET /users
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
