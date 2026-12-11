package cl.mipatita.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.mipatita.dto.LoginRequest;
import cl.mipatita.exception.CredencialesInvalidasException;
import cl.mipatita.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Endpoints de autenticación.
 *   POST /api/auth/login -> recibe correo y contraseña, responde el token (público)
 *   GET  /api/auth/yo    -> dice quién es el dueño del token (requiere token)
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest datos) {
        try {
            return ResponseEntity.ok(authService.login(datos));
        } catch (CredencialesInvalidasException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("mensaje", e.getMessage()));
        }
    }

    // Sirve para comprobar en el video que Spring reconoce el token
    @GetMapping("/yo")
    public Map<String, String> yo(Authentication autenticacion) {
        String rol = autenticacion.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
        return Map.of("email", autenticacion.getName(), "rol", rol);
    }
}