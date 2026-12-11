package cl.mipatita.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.mipatita.model.Usuario;

/**
 * Repositorio de usuarios.
 * findByEmail: Spring Data arma la consulta solo a partir del nombre del método
 * (SELECT * FROM usuarios WHERE email = ?).
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);
}