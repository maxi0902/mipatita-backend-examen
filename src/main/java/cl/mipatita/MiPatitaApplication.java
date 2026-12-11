package cl.mipatita;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del backend de MiPatita Shop (archivo de la BASE).
 * Al ejecutar main, Spring Boot levanta un servidor en el puerto 8080.
 */
@SpringBootApplication
public class MiPatitaApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiPatitaApplication.class, args);
    }
}
