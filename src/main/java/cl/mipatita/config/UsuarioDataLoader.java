package cl.mipatita.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import cl.mipatita.model.Rol;
import cl.mipatita.model.Usuario;
import cl.mipatita.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

/**
 * Crea 2 usuarios de prueba la primera vez que arranca el backend:
 *   admin@mipatita.cl   / Admin123    (rol ADMIN)
 *   cliente@mipatita.cl / Cliente123  (rol CLIENTE)
 * Las contraseñas se guardan encriptadas con BCrypt.
 */
@Component
@RequiredArgsConstructor
public class UsuarioDataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() > 0) {
            return;
        }
        usuarioRepository.save(Usuario.builder()
                .nombre("Administrador MiPatita").email("admin@mipatita.cl")
                .password(passwordEncoder.encode("Admin123")).rol(Rol.ADMIN).build());
        usuarioRepository.save(Usuario.builder()
                .nombre("Cliente Demo").email("cliente@mipatita.cl")
                .password(passwordEncoder.encode("Cliente123")).rol(Rol.CLIENTE).build());
    }
}