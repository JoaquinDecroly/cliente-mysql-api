package com.decroly.usuarios.config;

import com.decroly.usuarios.model.User;
import com.decroly.usuarios.repositories.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class datosIniciales {

    @Bean
    CommandLineRunner initData(UserRepository usuarioRepository) {

        return args -> {

            // Evitar duplicar los datos al reiniciar
            if (usuarioRepository.count() > 0) {
                return;
            }

            String[][] usuarios = {
                    {"12", "Norma", "Torres Nevárez", "norma.torresnevarez", "norma.torresnevarez@peticiones.online", "https://i.pravatar.cc/500?u=norma.torresnevarez@peticiones.online"},
                    {"14", "Graciela", "Ponce Abeyta", "graciela.ponceabeyta", "graciela.ponceabeyta@peticiones.online", "https://i.pravatar.cc/500?u=graciela.ponceabeyta@peticiones.online"},
                    {"15", "Rosa", "Polanco Melgar", "rosa.polancomelgar", "rosa.polancomelgar@peticiones.online", "https://i.pravatar.cc/500?u=rosa.polancomelgar@peticiones.online"},
                    {"3", "Emilio", "Alva Durán", "emilio.alva", "emilio.alvaduran@peticiones.online", "https://i.pravatar.cc/500?u=emilio.alvaduran@peticiones.online"},
                    {"6", "Débora", "Banda Alcalá", "debora.bandaalcala", "debora.bandaalcala@peticiones.online", "https://i.pravatar.cc/500?u=debora.bandaalcala@peticiones.online"},
                    {"4", "Armando", "Perea Sedillo", "armando.pereasedillo", "armando.pereasedillo@peticiones.online", "https://i.pravatar.cc/500?u=armando.pereasedillo@peticiones.online"},
                    {"10", "Gonzalo", "Álvarez Otero", "gonzalo.alvarezotero", "gonzalo.alvarezotero@peticiones.online", "https://i.pravatar.cc/500?u=gonzalo.alvarezotero@peticiones.online"},
                    {"11", "Raúl", "Ibarra Echevarría", "raul.ibarraechevarria", "raul.ibarraechevarria@peticiones.online", "https://i.pravatar.cc/500?u=raul.ibarraechevarria@peticiones.online"},
                    {"13", "Ernesto", "Alaníz Corral", "ernesto.alanizcorral", "ernesto.alanizcorral@peticiones.online", "https://i.pravatar.cc/500?u=ernesto.alanizcorral@peticiones.online"},
                    {"9", "Clemente", "Alonzo Mayorga", "clemente.alonzomayorga", "clemente.alonzomayorga@peticiones.online", "https://i.pravatar.cc/500?u=clemente.alonzomayorga@peticiones.online"}
            };

            for (String[] datos : usuarios) {

                User usuario = new User();

                usuario.setId(Long.parseLong(datos[0]));
                usuario.setNombre(datos[1]);
                usuario.setApellido(datos[2]);
                usuario.setUsername(datos[3]);
                usuario.setEmail(datos[4]);
                usuario.setImagen(datos[5]);
                usuario.setPassword("user12345");

                usuarioRepository.save(usuario);
            }

            System.out.println("Usuarios iniciales insertados correctamente.");
        };
    }
}

