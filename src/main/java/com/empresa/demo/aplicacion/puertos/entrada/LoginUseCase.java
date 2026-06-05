package com.empresa.demo.aplicacion.puertos.entrada;  //13

import com.empresa.demo.aplicacion.dto.AuthResponse;
import com.empresa.demo.aplicacion.dto.LoginRequest;
import com.empresa.demo.aplicacion.dto.RefreshTokenRequest;

public interface LoginUseCase {
    AuthResponse login(LoginRequest loginRequest);
    AuthResponse refresh(RefreshTokenRequest request);
}
