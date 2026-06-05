package com.empresa.demo.aplicacion.dto; //7

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegistrarRequest {
        private String correo;
        private String password;
        private String nombres;
        private String apellidos;
}
