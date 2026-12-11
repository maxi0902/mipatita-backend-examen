package cl.mipatita.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Lo que responde el backend si el login es correcto:
 * el token JWT y los datos que el frontend necesita mostrar.
 */
@Data
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private String nombre;
    private String email;
    private String rol;
}