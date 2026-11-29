// autor: PANDO REYES JOAQUIN ADRIAN

package Unidad1;

// Esta clase se encarga de registrar la identificación y contacto del solicitante.
// Los productos solicitados, cantidades y estados se registran en 'Pedido' y sus detalles.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cliente{

    // ATRIBUTOS

    // Identificador textual del cliente. Se conserva después de crear el cliente.
    private final String codigoCliente;    
    // Secuencia compartida. No identifica por sí mismo a una persona.
    private static int contadorClientes = 0;
    private final List<Pedido> pedidos = new ArrayList<>();
    private String nombre;
    private String telefono;
    
    // METODOS

    // Constructor. Inicializa un cliente válido y genera su código.
    public Cliente(String nombre, String telefono) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El telefono es obligatorio.");
        }

        contadorClientes++;
        this.codigoCliente = String.format("CLI-%04d", contadorClientes);
        this.nombre = nombre.trim();
        this.telefono = telefono.trim();
    }
    
    // Getter para codigoCliente. Devuelve el código del cliente sin modificarlo.
    public String getCodigoCliente() {
        return codigoCliente;
    }
    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }
     
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El telefono es obligatorio.");
        }
        this.telefono = telefono.trim();
    }
}