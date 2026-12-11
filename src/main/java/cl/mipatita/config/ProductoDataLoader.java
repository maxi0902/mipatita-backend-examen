package cl.mipatita.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import cl.mipatita.model.Producto;
import cl.mipatita.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class ProductoDataLoader implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    @Override
    public void run(String... args) {
        if (productoRepository.count() > 0) {
            return;
        }
        productoRepository.saveAll(List.of(
                Producto.builder().nombre("Purina Pro Plan Cachorros").categoria("Comidas Secas")
                        .descripcion("Fórmula rica en pollo y arroz. Ideal para un crecimiento fuerte.")
                        .precio(22990).imagen("/assets/Comida1.jpg").seccion("cachorros").destacado(true).build(),
                Producto.builder().nombre("Royal Canin Sensible").categoria("Comidas Húmedas")
                        .descripcion("Con vitaminas y prebióticos. Excelente para digestiones sensibles.")
                        .precio(24990).imagen("/assets/Comida2.jpg").seccion("cachorros").destacado(true).build(),
                Producto.builder().nombre("Purina Salmón (6 unidades)").categoria("Comida Adultos")
                        .descripcion("Elaborado con salmón real. Mantiene el pelaje brillante.")
                        .precio(32990).imagen("/assets/Comida3.jpg").seccion("adultos").destacado(false).build(),
                Producto.builder().nombre("Champion Dog Carnes (6)").categoria("Comida Adultos")
                        .descripcion("Mix de carnes premium con la energía para su rutina diaria.")
                        .precio(58490).imagen("/assets/Comida4.jpg").seccion("adultos").destacado(true).build(),
                Producto.builder().nombre("Bocados Rellenos (12)").categoria("Snacks y Premios")
                        .descripcion("Crujientes por fuera y suaves por dentro. Perfectos como premio.")
                        .precio(42990).imagen("/assets/Comida5.jpg").seccion("adultos").destacado(false).build()));
    }
}