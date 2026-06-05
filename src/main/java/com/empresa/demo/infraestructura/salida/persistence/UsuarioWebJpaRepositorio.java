package com.empresa.demo.infraestructura.salida.persistence; // 4
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioWebJpaRepositorio extends JpaRepository<UsuarioWebEntity, Long> {
    Optional<UsuarioWebEntity> findByCorreoElectronico(String correo);
    boolean existsByCorreoElectronico(String correo);
}
