package cl.mipatita.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA: usuarios que pueden iniciar sesión (tabla "usuarios").
 * La contraseña NUNCA se guarda en texto plano: se guarda encriptada con BCrypt.
 */
@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @JsonIgnore // nunca se envía al frontend
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING) // se guarda como texto: "ADMIN" o "CLIENTE"
    @Column(nullable = false)
    private Rol rol;
}