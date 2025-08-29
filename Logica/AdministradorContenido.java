package Logica;

import java.util.Date;

public class AdministradorContenido extends Usuario {
    private String permisosEdicion;
    public AdministradorContenido(String id, String nombre, String email, String passwordHash, String rol, Date fechaRegistro, boolean estadoCuenta, String permisosEdicion) {
        super(id, nombre, email, passwordHash, rol, fechaRegistro, estadoCuenta);
        this.permisosEdicion = permisosEdicion;
    }

    // Métodos específicos del Administrador de Contenido
    public void agregarProducto(Producto producto) {
        // Lógica para agregar un producto
    }

    public void eliminarProducto(Producto producto) {
        // Lógica para eliminar un producto
    }

    public void actualizarProducto(Producto producto) {
        // Lógica para actualizar un producto
    }

    public void gestionarCategorias(Categoria categoria) {
        // Lógica para gestionar categorías
    }
}