package com.empresa.demo.aplicacion.puertos.salida; //10

public interface PasswordEncoder {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
