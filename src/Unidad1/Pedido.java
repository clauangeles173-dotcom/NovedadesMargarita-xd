

package Unidad1;


import java.util.ArrayList;

public class Pedido {
    
    private final String codigoPedido;
    private static int contadorPedidos = 0;
    private String estado = "BORRADOR";
    private final Cliente cliente;
    private final ArrayList<DetallePedido> detalles = new ArrayList<>();
    private Reserva reserva;
    private Entrega entrega;
    
    public Pedido(Cliente cliente) {
    if (cliente == null) {
        throw new IllegalArgumentException(
                "El cliente es obligatorio.");
    }
    contadorPedidos++;
    this.codigoPedido = String.format("PED-%04d", contadorPedidos);
    this.cliente = cliente;
   }
    public String getCodigoPedido() {
        return codigoPedido;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public String getEstado() {
        return estado;
    }

        public Cliente getCliente() {
        return cliente;
    }

    public boolean agregarDetalle(String codigoProducto, int cantidad,
                                  double precioUnitario) {
        if (!"BORRADOR".equals(estado)) {
            return false;
        }
        detalles.add(new DetallePedido(codigoProducto, cantidad, precioUnitario));
        return true;
    }

    public boolean agregarDetalle(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }
        return agregarDetalle(producto.getCodigoProducto(), cantidad,
                              producto.getPrecio());
    }
    public List<DetallePedido> getDetalles() {
        return Collections.unmodifiableList(new ArrayList<>(detalles));
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido d : detalles) {
            total += d.getSubtotal();
        }
        return total;
    }
    public boolean cancelar() {
        if (!"BORRADOR".equals(estado)) {
            return false;
        }

        this.estado = "CANCELADO";
        return true;
    }
}
   
