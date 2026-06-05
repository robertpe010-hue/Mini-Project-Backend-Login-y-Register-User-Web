package com.empresa.demo.aplicacion.puertos.salida; // 2

import com.empresa.demo.domain.entities.UsersWeb;

public interface UsuarioWebRepositorio {
    UsersWeb findByCorreo(String correo);
    boolean existsByCorreo(String correo);
    UsersWeb save(UsersWeb usersWeb);
}
