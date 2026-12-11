package cl.mipatita.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

/**
 * Filtro que se ejecuta en CADA petición, antes del controlador.
 * Busca el encabezado  Authorization: Bearer <token>
 * Si el token es válido, le dice a Spring Security quién es el usuario y su rol.
 * Si no hay token o es inválido, la petición sigue sin usuario:
 * SecurityConfig decide si la ruta era pública o la rechaza con 401.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String encabezado = request.getHeader("Authorization");

        if (encabezado != null && encabezado.startsWith("Bearer ")) {
            String token = encabezado.substring(7); // lo que viene después de "Bearer "
            try {
                Claims datos = jwtService.leerToken(token);
                String rol = datos.get("rol", String.class);
                // Spring Security espera los roles con el prefijo ROLE_
                UsernamePasswordAuthenticationToken autenticacion = new UsernamePasswordAuthenticationToken(
                        datos.getSubject(), null, List.of(new SimpleGrantedAuthority("ROLE_" + rol)));
                SecurityContextHolder.getContext().setAuthentication(autenticacion);
            } catch (JwtException | IllegalArgumentException e) {
                // token falso o vencido: no se autentica a nadie
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);
    }
}