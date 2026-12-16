package com.decroly.usuarios.dto;

public record UserDto(
        Long id,
        String nombre,
        String apellido,
        String username,
        String email,
        String imagen,
        String password
) {
}
