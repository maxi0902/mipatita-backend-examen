package cl.mipatita.model;

/**
 * Perfiles de usuario.
 * ADMIN: puede crear, editar y eliminar productos.
 * CLIENTE: solo puede ver la tienda y usar el carrito.
 */
public enum Rol {
    ADMIN,
    CLIENTE
}