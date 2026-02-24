package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.mapper;
import com.pruebatecnica.aplicacionbancaria.domain.model.Usuario;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa.UsuarioEntity;

public class UsuarioPersistenceMapper {

    public static UsuarioEntity toEntity(Usuario usuario) {
        if (usuario== null) return null;
        return new UsuarioEntity(
                usuario.id(),
                usuario.userName(),
                usuario.password(),
                usuario.rol()
        );
    }

    public static Usuario toDomain(UsuarioEntity user) {
    if (user == null) return null;
    return new Usuario(
            user.getId(),
            user.getUserName(),
            user.getPassword(),
            user.getRol());
    }
}
