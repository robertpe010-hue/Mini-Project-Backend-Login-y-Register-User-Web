package com.empresa.demo.aplicacion.service; //15

import com.empresa.demo.aplicacion.dto.AuthResponse;
import com.empresa.demo.aplicacion.dto.LoginRequest;
import com.empresa.demo.aplicacion.puertos.entrada.LoginUseCase;
import com.empresa.demo.aplicacion.puertos.salida.PasswordEncoder;
import com.empresa.demo.aplicacion.puertos.salida.TokenProvider;
import com.empresa.demo.aplicacion.puertos.salida.UsuarioWebRepositorio;
import com.empresa.demo.domain.entities.UsersWeb;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LoginServicio implements LoginUseCase {
    private final UsuarioWebRepositorio userRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;

    public LoginServicio(UsuarioWebRepositorio userRepo,
                        PasswordEncoder passwordEncoder,
                        TokenProvider tokenProvider) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        UsersWeb usersWeb = userRepo.findByCorreo(request.getCorreo());
        if (usersWeb == null) {
            throw new RuntimeException("Credenciales inválidas");
        }

        if (!passwordEncoder.matches(request.getPassword(), usersWeb.getPasswordHash())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        usersWeb.setUltimologin(LocalDateTime.now());
        userRepo.save(usersWeb);

        String token = tokenProvider.generateToken(usersWeb);
        return new AuthResponse(token, usersWeb.getCorreoElectronico(), usersWeb.getNombres());
    }
}
