package com.empresa.demo.aplicacion.puertos.salida; //11

import com.empresa.demo.domain.entities.UsersWeb;

public interface TokenProvider {
    String generateToken(UsersWeb usersWeb);
    String generateRefreshToken(UsersWeb usersWeb);
    String extractCorreo(String token);
    boolean validateToken(String token);

}
