package com.example.cerberusvpn.controller;

import com.example.cerberusvpn.controller.dto.LoginRequest;
import com.example.cerberusvpn.controller.dto.LoginResponse;
import com.example.cerberusvpn.controller.dto.RegisterRequest;
import com.example.cerberusvpn.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public void register(@RequestBody @Valid RegisterRequest request) {
        authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }
}