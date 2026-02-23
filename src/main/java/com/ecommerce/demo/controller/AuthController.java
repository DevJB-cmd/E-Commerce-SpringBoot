// src/main/java/com/ecommerce/demo/controller/AuthController.java
package com.ecommerce.demo.controller;

import com.ecommerce.demo.dto.*;
import com.ecommerce.demo.entity.User;
import com.ecommerce.demo.repository.UserRepository;
import com.ecommerce.demo.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200") // ajustez si nécessaire
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager, UserRepository userRepo, PasswordEncoder encoder, JwtUtil jwtUtil){
        this.authManager = authManager;
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        if (userRepo.findByEmail(req.email).isPresent()) {
            return ResponseEntity.badRequest().body("Adresse e-mail déjà utilisée");
        }
        User u = new User();
        u.setEmail(req.email);
        u.setPassword(encoder.encode(req.password));
        u.setFirstName(req.firstName);
        u.setLastName(req.lastName);
        u.setRoles(List.of("USER"));
        User saved = userRepo.save(u);
        String token = jwtUtil.generateToken(saved.getEmail());
        saved.setPassword(null);
        return ResponseEntity.ok(new AuthResponse(token, saved));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email, req.password));
            User u = userRepo.findByEmail(req.email).orElseThrow();
            String token = jwtUtil.generateToken(u.getEmail());
            u.setPassword(null);
            return ResponseEntity.ok(new AuthResponse(token, u));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Identifiants invalides");
        }
    }
}