package cl.mipatita.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "productos")
@Data                 
@NoArgsConstructor    
@AllArgsConstructor   
@Builder              
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // SQLite asigna el id
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 60, message = "La categoría no puede tener más de 60 caracteres")
    @Column(nullable = false, length = 60)
    private String categoria;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 300, message = "La descripción no puede tener más de 300 caracteres")
    @Column(nullable = false, length = 300)
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 1, message = "El precio debe ser mayor a 0")
    @Column(nullable = false)
    private Integer precio;

    @Size(max = 255, message = "La ruta de la imagen es muy larga")
    private String imagen;

    @NotBlank(message = "La sección es obligatoria")
    @Pattern(regexp = "cachorros|adultos", message = "La sección debe ser cachorros o adultos")
    @Column(nullable = false)
    private String seccion;

    @Builder.Default
    private Boolean destacado = false;
}