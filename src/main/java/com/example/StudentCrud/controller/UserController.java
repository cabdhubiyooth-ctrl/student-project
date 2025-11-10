package com.example.StudentCrud.controller;





import com.example.StudentCrud.repository.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins ="http://localhost:5173")
public class UserController {

    private final UserRepository repo;
    public UserController(UserRepository repo) { this.repo = repo; }

    @GetMapping("/me")
    public ResponseEntity<?> me(@AuthenticationPrincipal String username) {
        if (username == null) {
            return ResponseEntity.status(401).body("Not authenticated");
        }
        return ResponseEntity.ok(repo.findByUsername(username).orElseThrow());
    }
}
