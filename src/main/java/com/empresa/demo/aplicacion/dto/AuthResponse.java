package com.empresa.demo.aplicacion.dto; //9

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class AuthResponse {
    private String token;
    private String refreshToken;
    private String correo;
    private String nombres;
}
