package com.example.cerberusvpn.service;

import com.example.cerberusvpn.config.JwtService;
import com.example.cerberusvpn.controller.dto.LoginRequest;
import com.example.cerberusvpn.controller.dto.LoginResponse;
import com.example.cerberusvpn.controller.dto.RegisterRequest;
import com.example.cerberusvpn.model.User;
import com.example.cerberusvpn.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {

        // 1. Verifica se já existe
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email já cadastrado");
        }

        // 2. Faz hash da senha
        String hashedPassword = passwordEncoder.encode(request.password());

        // 3. Cria usuário
        User user = User.builder()
                .email(request.email())
                .password(hashedPassword)
                .build();

        // 4. Salva
        userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {

        // 1. Busca usuário
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // 2. Valida senha
        boolean senhaValida = passwordEncoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!senhaValida) {
            throw new RuntimeException("Senha inválida");
        }

        // 3. Gera token
        String token = jwtService.generateToken(user.getEmail());

        // 4. Retorna resposta
        return new LoginResponse(token);
    }
}