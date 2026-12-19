package com.decroly.usuarios.dto;

public record UserDto(
        String _id,
        Long id,
        String nombre,
        String apellido,
        String username,
        String email,
        String imagen,
        String password
) {
}
