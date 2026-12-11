package cl.mipatita.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.mipatita.exception.RecursoNoEncontradoException;
import cl.mipatita.model.Producto;
import cl.mipatita.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;

/**
 * Servicio: la lógica de negocio de los productos.
 * El controlador no habla directo con la base de datos: llama a este servicio,
 * y el servicio usa el repositorio.
 */
@Service
@RequiredArgsConstructor // Lombok crea el constructor que recibe el repositorio
public class ProductoService {

    private final ProductoRepository productoRepository;

    // Leer todos
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    // Leer uno (o error 404)
    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un producto con id " + id));
    }

    // Crear
    public Producto crear(Producto producto) {
        producto.setId(null); // el id lo asigna la base de datos
        if (producto.getDestacado() == null) {
            producto.setDestacado(false);
        }
        return productoRepository.save(producto);
    }

    // Actualizar: busca el existente y le copia los datos nuevos
    public Producto actualizar(Long id, Producto datos) {
        Producto existente = obtener(id);
        existente.setNombre(datos.getNombre());
        existente.setCategoria(datos.getCategoria());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setImagen(datos.getImagen());
        existente.setSeccion(datos.getSeccion());
        existente.setDestacado(datos.getDestacado() != null && datos.getDestacado());
        return productoRepository.save(existente);
    }

    // Eliminar (si no existe, error 404)
    public void eliminar(Long id) {
        obtener(id);
        productoRepository.deleteById(id);
    }
}