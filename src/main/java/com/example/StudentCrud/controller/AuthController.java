package com.example.StudentCrud.controller;

import com.example.StudentCrud.dto.AuthResponse;
import com.example.StudentCrud.dto.LoginRequest;
import com.example.StudentCrud.dto.RegisterRequest;
import com.example.StudentCrud.model.User;
import com.example.StudentCrud.repository.UserRepository;
import com.example.StudentCrud.security.JwtUtil;
import com.example.StudentCrud.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@CrossOrigin(origins ="http://localhost:5173")
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.authService = authService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User u = authService.register(req);
        return ResponseEntity.ok(new AuthResponse("registered", u.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req, HttpServletResponse response) {
        Optional<User> opt = userRepository.findByUsername(req.username());
        if (opt.isEmpty() || !passwordEncoder.matches(req.password(), opt.get().getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AuthResponse("Invalid credentials", null));
        }
        String token = jwtUtil.generateToken(req.username());

        // Create HttpOnly cookie
        ResponseCookie cookie = ResponseCookie.from("jwt", token)
                .httpOnly(true)
                .secure(false)       // set true in production (HTTPS)
                .path("/")
                .maxAge(3600)        // seconds
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new AuthResponse("logged-in", req.username()));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        // Clear cookie by returning expired cookie
        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new AuthResponse("logged-out", null));
    }
}

