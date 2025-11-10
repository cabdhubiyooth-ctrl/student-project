package com.example.StudentCrud.service;


import com.example.StudentCrud.dto.RegisterRequest;
import com.example.StudentCrud.model.User;
import com.example.StudentCrud.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest req){
        if(userRepository.existsByUsername(req.username())){
            throw new RuntimeException("Username already taken");
        }
        User u = new User();
        u.setUsername(req.username());
        u.setPassword(passwordEncoder.encode(req.password()));
        return userRepository.save(u);
    }
}
