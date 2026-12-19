package com.decroly.usuarios.services;

import com.decroly.usuarios.dto.PaginaDto;
import com.decroly.usuarios.dto.UserCrearDto;
import com.decroly.usuarios.dto.UserDto;
import com.decroly.usuarios.exceptions.EmailDuplicadoException;
import com.decroly.usuarios.exceptions.PeticionIncorrectaException;
import com.decroly.usuarios.exceptions.RecursoNoEncontradoException;
import com.decroly.usuarios.model.User;
import com.decroly.usuarios.repositories.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceJpa implements UserService {

    private final UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;


    @Transactional(readOnly = true)
    @Override
    public PaginaDto<User> listar(Pageable pageable) {
        return PaginaDto.desde(userRepository.findAll(pageable));
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto buscarPorId(Long id) {
        validarId(id);
        return convertirADto(buscarEntidad(id));
    }

    @Override
    @Transactional
    public UserDto crear(UserCrearDto datos) {
        User user = new User();
        user.set_id(UUID.randomUUID().toString().replace("-", "").substring(0, 24));
        user.setId(
                userRepository.findTopByOrderByIdDesc()
                        .map(ultimo -> ultimo.getId() + 1)
                        .orElse(1L)
        );

        user.setNombre(datos.nombre());
        user.setApellido(datos.apellido());
        user.setUsername(datos.username());
        user.setEmail(datos.email());
        user.setImagen(datos.imagen());
        user.setPassword(datos.password());

        entityManager.persist(user);
        return convertirADto(user);
    }

    @Override
    public UserDto modificar(Long id, UserCrearDto datos) {
        validarId(id);

        User user = buscarEntidad(id);
        comprobarEmailDisponible(datos.email(), id);
        copiarDatos(datos, user);

        return convertirADto(userRepository.save(user));
    }

    @Override
    public void borrar(Long id) {
        validarId(id);
        User user = buscarEntidad(id);
        userRepository.delete(user);
    }

    private User buscarEntidad(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe ningún usuario con el id " + id
                ));
    }

    private void comprobarEmailDisponible(String email, Long idActual) {
        boolean existe = idActual == null
                ? userRepository.existsByEmail(email)
                : userRepository.existsByEmailAndIdNot(email, idActual);

        if (existe) {
            throw new EmailDuplicadoException("Ya existe un usuario con el email " + email);
        }
    }

    private void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new PeticionIncorrectaException("El id debe ser un número positivo");
        }
    }

    private void copiarDatos(UserCrearDto datos, User user) {
        user.setNombre(datos.nombre().trim());
        user.setApellido(datos.apellido().trim());
        user.setEmail(datos.email().trim().toLowerCase());
        user.setUsername(datos.username().trim());
        user.setImagen(datos.imagen().trim());
        user.setPassword(datos.password().trim());
    }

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
