package com.empresa.demo.aplicacion.puertos.entrada; //12

import com.empresa.demo.aplicacion.dto.AuthResponse;
import com.empresa.demo.aplicacion.dto.RegistrarRequest;

public interface RegistrarUseCase {
    AuthResponse registrar(RegistrarRequest registrarRequest);
}
