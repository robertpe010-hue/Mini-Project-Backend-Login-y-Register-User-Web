package com.empresa.demo.aplicacion.service; //14

import com.empresa.demo.aplicacion.dto.AuthResponse;
import com.empresa.demo.aplicacion.dto.RegistrarRequest;
import com.empresa.demo.aplicacion.puertos.entrada.RegistrarUseCase;
import com.empresa.demo.aplicacion.puertos.salida.PasswordEncoder;
import com.empresa.demo.aplicacion.puertos.salida.TokenProvider;
import com.empresa.demo.aplicacion.puertos.salida.UsuarioWebRepositorio;
import com.empresa.demo.domain.entities.UsersWeb;
import com.empresa.demo.domain.excepciones.BusinessException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RegistrarServicio implements RegistrarUseCase {
    private final UsuarioWebRepositorio userRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;

    public RegistrarServicio(UsuarioWebRepositorio userRepo,
                           PasswordEncoder passwordEncoder,
                           TokenProvider tokenProvider) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public AuthResponse registrar(RegistrarRequest request) {
        if (userRepo.existsByCorreo(request.getCorreo())) {
            throw BusinessException.correoDuplicado();
        }

        UsersWeb usersWeb = new UsersWeb();
        usersWeb.setNombres(request.getNombres());
        usersWeb.setApellidos(request.getApellidos());
        usersWeb.setCorreoElectronico(request.getCorreo());
        usersWeb.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        usersWeb.setFechaRegistro(LocalDateTime.now());
        usersWeb.setActivo(true);
        usersWeb.setUltimologin(LocalDateTime.now());

        UsersWeb savedUser = userRepo.save(usersWeb);
        String token = tokenProvider.generateToken(savedUser);
        String refreshToken = tokenProvider.generateRefreshToken(savedUser);

        return new AuthResponse(token, refreshToken, savedUser.getCorreoElectronico(), savedUser.getNombres());
    }
}
