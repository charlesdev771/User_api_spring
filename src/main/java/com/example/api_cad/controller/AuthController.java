package com.example.api_cad.controller;
import com.example.api_cad.dto.LoginRequest;
import com.example.api_cad.model.Usuario;
import com.example.api_cad.repository.UsuarioRepository;
import com.example.api_cad.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth") // Main for this controller
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepo;

    public AuthController(JwtUtil jwtUtil, UsuarioRepository usuarioRepo) {
        this.jwtUtil = jwtUtil;
        this.usuarioRepo = usuarioRepo;
    }

    // Login
    @PostMapping("/login")

    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        System.out.println("Recebido login: " + request.getEmail() + " / " + request.getPassword());
        Optional<Usuario> usuarioOpt = usuarioRepo.findByEmail(request.getEmail());

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(401).body("Usuário não encontrado");
        }

        Usuario usuario = usuarioOpt.get();

        // Use Hash in your password!!!
        if (!usuario.getPassword().equals(request.getPassword())) {
            return ResponseEntity.status(401).body("Senha incorreta");
        }

        String token = jwtUtil.gerarToken(usuario.getEmail());
        return ResponseEntity.ok(token);


    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok("Logout realizado com sucesso");
    }
}
