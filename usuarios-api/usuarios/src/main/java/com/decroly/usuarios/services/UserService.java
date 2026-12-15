package com.decroly.usuarios.services;

import com.decroly.usuarios.dto.PaginaDto;
import com.decroly.usuarios.dto.UserCrearDto;
import com.decroly.usuarios.dto.UserDto;
import com.decroly.usuarios.model.User;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

public interface UserService {

    @Transactional(readOnly = true)
    PaginaDto<User> listar(Pageable pageable);

    UserDto buscarPorId(Long id);
    UserDto crear(UserCrearDto datos);
    UserDto modificar(Long id, UserCrearDto datos);
    void borrar(Long id);
}
