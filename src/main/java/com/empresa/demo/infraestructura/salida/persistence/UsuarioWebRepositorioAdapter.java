package com.empresa.demo.infraestructura.salida.persistence; //6

import com.empresa.demo.aplicacion.puertos.salida.UsuarioWebRepositorio;
import com.empresa.demo.domain.entities.UsersWeb;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UsuarioWebRepositorioAdapter implements UsuarioWebRepositorio {
    private final UsuarioWebJpaRepositorio jpaRepositorio;
    private final UsuarioWebMapper mapper;

    public UsuarioWebRepositorioAdapter(UsuarioWebJpaRepositorio jpaRepositorio, UsuarioWebMapper mapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.mapper = mapper;
    }
    @Override
    public UsersWeb findByCorreo(String correo){
        Optional<UsuarioWebEntity> opt = jpaRepositorio.findByCorreoElectronico(correo);
        if(opt.isPresent()){
            return mapper.toDomain(opt.get());
        }
        return null;
    }

    @Override
    public boolean existsByCorreo(String correo){
        return  jpaRepositorio.existsByCorreoElectronico(correo);
    }

    @Override
    public UsersWeb save(UsersWeb usersWeb){
        UsuarioWebEntity entity = mapper.toEntity(usersWeb);
        UsuarioWebEntity saved = jpaRepositorio.save(entity);
        return mapper.toDomain(saved);

    }

}
