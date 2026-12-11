package cl.mipatita.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.mipatita.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}