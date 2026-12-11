package cl.mipatita.exception;

/**
 * Se lanza cuando el correo no existe o la contraseña no coincide.
 * El mensaje es el mismo en los dos casos, así nadie puede averiguar
 * qué correos están registrados.
 */
public class CredencialesInvalidasException extends RuntimeException {

    public CredencialesInvalidasException() {
        super("Correo o contraseña incorrectos");
    }
}