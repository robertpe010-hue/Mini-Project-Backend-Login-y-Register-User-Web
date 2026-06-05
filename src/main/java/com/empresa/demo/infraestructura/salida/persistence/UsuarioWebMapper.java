package com.empresa.demo.infraestructura.salida.persistence; // 5

import com.empresa.demo.domain.entities.UsersWeb;
import org.springframework.stereotype.Component;

@Component
public class UsuarioWebMapper {
    public UsuarioWebEntity toEntity(UsersWeb domain){
        if (domain == null) return null;

        UsuarioWebEntity entity = new UsuarioWebEntity();

        entity.setId(domain.getId());
        entity.setNombres(domain.getNombres());
        entity.setApellidos(domain.getApellidos());
        entity.setCorreoElectronico(domain.getCorreoElectronico());
        entity.setPasswordHash(domain.getPasswordHash());
        entity.setFechaRegistro(domain.getFechaRegistro());
        entity.setActivo(domain.getActivo());
        entity.setUltimologin(domain.getUltimologin());
        return entity;
    }

    public UsersWeb toDomain(UsuarioWebEntity entity) {
        if (entity == null) return null;

        UsersWeb domain = new UsersWeb();

        domain.setId(entity.getId());
        domain.setNombres(entity.getNombres());
        domain.setApellidos(entity.getApellidos());
        domain.setCorreoElectronico(entity.getCorreoElectronico());
        domain.setPasswordHash(entity.getPasswordHash());
        domain.setFechaRegistro(entity.getFechaRegistro());
        domain.setActivo(entity.getActivo());
        domain.setUltimologin(entity.getUltimologin());

        return domain;
    }
}
