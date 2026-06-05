package com.empresa.demo.domain.entities; // 1

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UsersWeb {
    private Long id;
    private String nombres;
    private String apellidos;
    private String correoElectronico;
    private String passwordHash;
    private LocalDateTime fechaRegistro;
    private Boolean activo;
    private LocalDateTime ultimologin;
}
