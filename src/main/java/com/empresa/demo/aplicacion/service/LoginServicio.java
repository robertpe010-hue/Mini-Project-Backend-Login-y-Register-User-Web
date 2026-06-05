package com.empresa.demo.aplicacion.service; //15

import com.empresa.demo.aplicacion.dto.AuthResponse;
import com.empresa.demo.aplicacion.dto.LoginRequest;
import com.empresa.demo.aplicacion.dto.RefreshTokenRequest;
import com.empresa.demo.aplicacion.puertos.entrada.LoginUseCase;
import com.empresa.demo.aplicacion.puertos.salida.PasswordEncoder;
import com.empresa.demo.aplicacion.puertos.salida.TokenProvider;
import com.empresa.demo.aplicacion.puertos.salida.UsuarioWebRepositorio;
import com.empresa.demo.domain.entities.UsersWeb;
import com.empresa.demo.domain.excepciones.BusinessException;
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
            throw BusinessException.credencialesInvalidas();
        }

        if (!passwordEncoder.matches(request.getPassword(), usersWeb.getPasswordHash())) {
            throw BusinessException.credencialesInvalidas();
        }

        usersWeb.setUltimologin(LocalDateTime.now());
        userRepo.save(usersWeb);

        String token = tokenProvider.generateToken(usersWeb);
        String refreshToken = tokenProvider.generateRefreshToken(usersWeb);
        return new AuthResponse(token, refreshToken, usersWeb.getCorreoElectronico(), usersWeb.getNombres());
    }

    @Override
    public AuthResponse refresh(RefreshTokenRequest request) {
        String correo = tokenProvider.extractCorreo(request.getRefreshToken());
        if (correo == null || !tokenProvider.validateToken(request.getRefreshToken())) {
            throw BusinessException.refreshInvalido();
        }

        UsersWeb usersWeb = userRepo.findByCorreo(correo);
        if (usersWeb == null) {
            throw BusinessException.usuarioNoEncontrado();
        }

        String newToken = tokenProvider.generateToken(usersWeb);
        String newRefresh = tokenProvider.generateRefreshToken(usersWeb);
        return new AuthResponse(newToken, newRefresh, usersWeb.getCorreoElectronico(), usersWeb.getNombres());
    }
}
