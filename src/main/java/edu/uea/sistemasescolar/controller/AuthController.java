package edu.uea.sistemasescolar.controller;

import edu.uea.sistemasescolar.dto.AuthRequest;
import edu.uea.sistemasescolar.dto.AuthResponse;
import edu.uea.sistemasescolar.model.User;
import edu.uea.sistemasescolar.repository.UserRepository;
import edu.uea.sistemasescolar.security.JwtTokenProvider;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authManager, JwtTokenProvider tokenProvider, UserRepository userRepo, PasswordEncoder passwordEncoder){
        this.authManager = authManager; this.tokenProvider = tokenProvider; this.userRepo = userRepo; this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest dto) {
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
        String token = tokenProvider.generateToken(auth);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepo.findByUsername(user.getUsername()).isPresent()) return ResponseEntity.badRequest().body("Username já existe");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);
        return ResponseEntity.ok("Usuário criado");
    }
}
