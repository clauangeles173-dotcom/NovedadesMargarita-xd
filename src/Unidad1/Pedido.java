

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

    public String getEstado() {
        return estado;
    }

    public boolean agregarDetalle(String codigoProducto, int cantidad,
                                  double precioUnitario) {
        if (!"BORRADOR".equals(estado)) {
            return false;
        }
        detalles.add(new DetallePedido(codigoProducto, cantidad, precioUnitario));
        return true;
    }
    
    public String getCodigoCliente() {
    return cliente.getCodigoCliente();
    }
    
    public boolean agregarDetalle(Producto producto, int cantidad) {
    if (!"BORRADOR".equals(estado) || producto == null || cantidad <= 0) {
        return false;
    }
    for (DetallePedido detalle : detalles) {
        if (detalle.getCodigoProducto().equals(producto.getCodigoProducto())) {
            return false;
        }
    }
    if (!Double.isFinite(cantidad * producto.getPrecio())) {
        return false;
    }
    detalles.add(new DetallePedido(producto, cantidad, producto.getPrecio()));
    return true;
    }
}
   
