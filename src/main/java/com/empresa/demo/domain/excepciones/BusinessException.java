package com.empresa.demo.domain.excepciones; //21

import org.springframework.http.HttpStatus;

public class BusinessException extends RuntimeException {
    private final HttpStatus status;

    public BusinessException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public static BusinessException correoDuplicado() {
        return new BusinessException("El correo ya está registrado", HttpStatus.CONFLICT);
    }

    public static BusinessException credencialesInvalidas() {
        return new BusinessException("Credenciales inválidas", HttpStatus.UNAUTHORIZED);
    }

    public static BusinessException refreshInvalido() {
        return new BusinessException("Refresh token inválido o expirado", HttpStatus.UNAUTHORIZED);
    }

    public static BusinessException usuarioNoEncontrado() {
        return new BusinessException("Usuario no encontrado", HttpStatus.NOT_FOUND);
    }
}
