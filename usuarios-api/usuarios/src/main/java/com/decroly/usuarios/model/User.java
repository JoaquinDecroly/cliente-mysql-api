package com.decroly.usuarios.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios",
       uniqueConstraints = {@UniqueConstraint(name = "uk_usuarios_email", columnNames = "email"),
                           @UniqueConstraint(name = "uk_usuarios_username", columnNames = "username")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Column(name = "_id", length = 24, nullable = false)
    private String _id;

    @Id
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(nullable = false, length = 50, unique = true)
    private String username;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(nullable = false, length = 500)
    private String imagen;

    @Column(nullable = false)
    private String password;
}
