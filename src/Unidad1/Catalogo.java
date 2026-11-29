
package Unidad1;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class Catalogo {
    //Declaracion de atributos de catalogo
    private String nombre;
    private String descripcion;
    
    //Constructor Catalogo, donde valida el la existencia del parametro nombre y el parametro descripcion
    private final List<Producto> productos = new ArrayList<>();
    
    public Catalogo(String nombre, String descripcion) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del catalogo es obligatorio.");
        }

        this.nombre = nombre.trim();

       
        if (descripcion == null) {
            this.descripcion = "";
        } else {
            this.descripcion = descripcion.trim();
        }
    }
        public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    //Metodo setNombre, validando que exista un nombre de catalogo
   public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del catalogo es obligatorio.");
        }

        this.nombre = nombre.trim();
    }

    //Metodo setDescripcion, si guarda null, guarda una cadena vacia, si llega un texto, quita los espacios del inicio y final
    public void setDescripcion(String descripcion) {
        if (descripcion == null) {
            this.descripcion = "";
        } else {
            this.descripcion = descripcion.trim();
        }
    } 
    public boolean agregarProducto(Producto producto) {
    if (producto == null
            || buscarProductos(producto.getCodigoProducto()) != null) {
        return false;
    }
    return productos.add(producto);
   }
    public boolean retirarProducto(String codigo) {
    Producto encontrado = buscarProductos(codigo);
    if (encontrado == null) {
        return false;
    }
    return productos.remove(encontrado);
    }

    public Producto buscarProductos(String codigo) {
    if (codigo == null || codigo.trim().isEmpty()) {
        return null;
    }
    String buscado = codigo.trim();
    for (Producto producto : productos) {
        if (producto.getCodigoProducto().equalsIgnoreCase(buscado)) {
            return producto;
        }
    }
    return null;
}



}