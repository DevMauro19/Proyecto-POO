package Logica;

import java.util.List;

public class Categoria {
    private String id;
    private String nombre;
    private String descripcion;
    private  List<Producto> producto;

    public Categoria(String id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    
    public void agregarProducto(Producto p) {
        producto.add(p);
    }
    public void eliminarProducto(Producto p) {
        producto.remove(p);
    }
    public List<Producto> getProducto() {
        return producto;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return this.id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return this.nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getDescripcion() {
        return this.descripcion;
    }
}
