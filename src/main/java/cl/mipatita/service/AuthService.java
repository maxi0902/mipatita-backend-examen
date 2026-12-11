package cl.mipatita.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cl.mipatita.dto.LoginRequest;
import cl.mipatita.dto.LoginResponse;
import cl.mipatita.exception.CredencialesInvalidasException;
import cl.mipatita.model.Usuario;
import cl.mipatita.repository.UsuarioRepository;
import cl.mipatita.security.JwtService;
import lombok.RequiredArgsConstructor;

/**
 * Lógica del inicio de sesión:
 * 1) busca el usuario por correo, 2) compara la contraseña con BCrypt,
 * 3) si todo calza, crea el token JWT.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest datos) {
        String email = datos.getEmail().trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(CredencialesInvalidasException::new);

        // matches compara el texto escrito con el hash guardado
        if (!passwordEncoder.matches(datos.getPassword(), usuario.getPassword())) {
            throw new CredencialesInvalidasException();
        }

        String token = jwtService.generarToken(usuario);
        return new LoginResponse(token, usuario.getNombre(), usuario.getEmail(), usuario.getRol().name());
    }
}