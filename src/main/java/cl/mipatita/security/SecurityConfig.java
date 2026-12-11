package cl.mipatita.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SEGURIDAD TEMPORAL (archivo de la BASE).
 *
 * Por ahora deja TODO abierto, para que P1 pueda probar el CRUD de productos
 * mientras P2 construye la seguridad real.
 *
 * P2 reemplaza este archivo COMPLETO por la versión con JWT y roles
 * (ver la guía del equipo, sección de P2).
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }
}
