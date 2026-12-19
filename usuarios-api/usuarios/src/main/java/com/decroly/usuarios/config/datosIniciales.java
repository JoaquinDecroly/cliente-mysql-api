package com.decroly.usuarios.config;

import com.decroly.usuarios.model.User;
import com.decroly.usuarios.repositories.UserRepository;
import jakarta.persistence.EntityManager;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration
public class datosIniciales {

    @Bean
    CommandLineRunner initData(
            UserRepository usuarioRepository,
            EntityManager entityManager,
            PlatformTransactionManager transactionManager
    ) {
        return args -> {
            // _id, id, nombre, apellido, username, email, imagen, password
            String[][] usuarios = {
                    {"63740fede2c75d8744f80a4a", "12", "Norma", "Torres Nevárez", "norma.torresnevarez", "norma.torresnevarez@peticiones.online", "https://i.pravatar.cc/500?u=norma.torresnevarez@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a4c", "14", "Graciela", "Ponce Abeyta", "graciela.ponceabeyta", "graciela.ponceabeyta@peticiones.online", "https://i.pravatar.cc/500?u=graciela.ponceabeyta@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a4d", "15", "Rosa", "Polanco Melgar", "rosa.polanco", "rosa.polancomelgar@peticiones.online", "https://i.pravatar.cc/500?u=rosa.polancomelgar@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a42", "3", "Emilio", "Alva Durán", "emilio.alva", "emilio.alvaduran@peticiones.online", "https://i.pravatar.cc/500?u=emilio.alvaduran@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a45", "6", "Débora", "Banda Alcalá", "debora.banda", "debora.banda@peticiones.online", "https://i.pravatar.cc/500?u=debora.banda@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a43", "4", "Armando", "Perea Sedillo", "armando.perea", "armando.perea@peticiones.online", "https://i.pravatar.cc/500?u=armando.perea@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a49", "10", "Gonzalo", "Álvarez Otero", "gonzalo.alvarezotero", "gonzalo.alvarezotero@peticiones.online", "https://i.pravatar.cc/500?u=gonzalo.alvarezotero@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a48", "11", "Raúl", "Ibarra Echevarría", "raul.ibarraechevarria", "raul.ibarraechevarria@peticiones.online", "https://i.pravatar.cc/500?u=raul.ibarraechevarria@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a4b", "13", "Ernesto", "Alaníz Corral", "ernesto.alanizcorral", "ernesto.alanizcorral@peticiones.online", "https://i.pravatar.cc/500?u=ernesto.alanizcorral@peticiones.online", "user12345"},
                    {"63740fede2c75d8744f80a3f", "9", "Clemente", "Alonzo Mayorga", "clemente.alonzomayorga", "clemente.alonzomayorga@peticiones.online", "https://i.pravatar.cc/500?u=clemente.alonzomayorga@peticiones.online", "user12345"}
            };

            TransactionTemplate transaccion =
                    new TransactionTemplate(transactionManager);

            transaccion.executeWithoutResult(status -> {
                for (String[] datos : usuarios) {
                    if (usuarioRepository.existsByUsername(datos[4])) {
                        continue;
                    }

                    User usuario = new User();
                    usuario.set_id(datos[0]);
                    usuario.setId(Long.valueOf(datos[1]));
                    usuario.setNombre(datos[2]);
                    usuario.setApellido(datos[3]);
                    usuario.setUsername(datos[4]);
                    usuario.setEmail(datos[5]);
                    usuario.setImagen(datos[6]);
                    usuario.setPassword(datos[7]);

                    entityManager.persist(usuario);
                }
            });
        };
    }
}