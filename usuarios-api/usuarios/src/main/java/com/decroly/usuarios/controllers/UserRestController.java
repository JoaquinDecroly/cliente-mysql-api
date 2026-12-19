package com.decroly.usuarios.controllers;

import com.decroly.usuarios.dto.PaginaDto;
import com.decroly.usuarios.dto.UserCrearDto;
import com.decroly.usuarios.dto.UserDto;
import com.decroly.usuarios.model.User;
import com.decroly.usuarios.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;

    @GetMapping
    public PaginaDto<UserDto> listar(Pageable pageable) {
        PaginaDto<User> pagina = userService.listar(pageable);
        return new PaginaDto<>(
                pagina.contenido().stream().map(this::convertirADto).toList(),
                pagina.pagina(),
                pagina.tamano(),
                pagina.totalElementos(),
                pagina.totalPaginas()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(userService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<UserDto> crear(@Valid @RequestBody UserCrearDto datos) {
        UserDto creado = userService.crear(datos);
        return ResponseEntity
                .created(URI.create("/api/usuarios/" + creado.id()))
                .body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> modificar(
            @PathVariable Long id,
            @Valid @RequestBody UserCrearDto datos
    ) {
        return ResponseEntity.ok(userService.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        userService.borrar(id);
        return ResponseEntity.noContent().build();
    }


    //---------------EXTRA----------------------
    private UserDto convertirADto(User user) {
        return new UserDto(
                user.get_id(),
                user.getId(),
                user.getNombre(),
                user.getApellido(),
                user.getUsername(),
                user.getEmail(),
                user.getImagen(),
                user.getPassword()
        );
    }
}
