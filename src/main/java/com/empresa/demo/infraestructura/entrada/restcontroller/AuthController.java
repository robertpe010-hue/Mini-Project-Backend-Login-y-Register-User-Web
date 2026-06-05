package com.empresa.demo.infraestructura.entrada.restcontroller;  //20

import com.empresa.demo.aplicacion.dto.AuthResponse;
import com.empresa.demo.aplicacion.dto.LoginRequest;
import com.empresa.demo.aplicacion.dto.RefreshTokenRequest;
import com.empresa.demo.aplicacion.dto.RegistrarRequest;
import com.empresa.demo.aplicacion.puertos.entrada.LoginUseCase;
import com.empresa.demo.aplicacion.puertos.entrada.RegistrarUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final RegistrarUseCase registerUseCase;
    private final LoginUseCase loginUseCase;

    public AuthController(RegistrarUseCase registerUseCase, LoginUseCase loginUseCase) {
        this.registerUseCase = registerUseCase;
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegistrarRequest request) {
        return ResponseEntity.ok(registerUseCase.registrar(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(loginUseCase.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(loginUseCase.refresh(request));
    }

}
