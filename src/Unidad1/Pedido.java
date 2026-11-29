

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
    public boolean confirmarReserva(ArrayList<Inventario> inventarios) {
        if (!"BORRADOR".equals(estado) || detalles.isEmpty() || inventarios == null) {
            return false;
        }

        for (DetallePedido detalle : detalles) {
            Inventario encontrado = null;
            for (Inventario inv : inventarios) {
                if (inv != null
                        && inv.getCodigoProducto().equals(detalle.getCodigoProducto())) {
                    encontrado = inv;
                    break;
                }
            }
            if (encontrado == null
                    || encontrado.getCantidadDisponible() < detalle.getCantidad()) {
                return false;
            }
        }

        for (DetallePedido detalle : detalles) {
            for (Inventario inv : inventarios) {
                if (inv != null
                        && inv.getCodigoProducto().equals(detalle.getCodigoProducto())) {
                    inv.reservarUnidades(detalle.getCantidad());
                    break;
                }
            }
        }

        this.reserva = new Reserva(this);
        this.reserva.activar();
        this.estado = "RESERVADO";
        return true;
    }
    public boolean cancelar(ArrayList<Inventario> inventarios) {
        if ("BORRADOR".equals(estado)) {
            this.estado = "CANCELADO";
            return true;
        }

        if ("RESERVADO".equals(estado)) {
            if (inventarios == null) {
                return false;
            }

            // 1. Verificación previa de unidades reservadas
            for (DetallePedido detalle : detalles) {
                Inventario encontrado = null;
                for (Inventario inv : inventarios) {
                    if (inv != null
                            && inv.getCodigoProducto().equals(detalle.getCodigoProducto())) {
                        encontrado = inv;
                        break;
                    }
                }
                if (encontrado == null
                        || encontrado.getCantidadReservada() < detalle.getCantidad()) {
                    return false;
                }
            }

            // 2. Liberación de unidades en cada inventario
            for (DetallePedido detalle : detalles) {
                for (Inventario inv : inventarios) {
                    if (inv != null
                            && inv.getCodigoProducto().equals(detalle.getCodigoProducto())) {
                        inv.liberarUnidades(detalle.getCantidad());
                        break;
                    }
                }
            }

            if (this.reserva != null) {
                this.reserva.liberar();
            }
            this.estado = "CANCELADO";
            return true;
        }

        return false;
    }
    public boolean registrarEntrega(String fecha, ArrayList<Inventario> inventarios) {
        if (!"RESERVADO".equals(estado)
                || fecha == null || fecha.trim().isEmpty()
                || inventarios == null) {
            return false;
        }

        for (DetallePedido detalle : detalles) {
            Inventario encontrado = null;
            for (Inventario inv : inventarios) {
                if (inv != null
                        && inv.getCodigoProducto().equals(detalle.getCodigoProducto())) {
                    encontrado = inv;
                    break;
                }
            }
            if (encontrado == null
                    || encontrado.getCantidadReservada() < detalle.getCantidad()) {
                return false;
            }
        }


        for (DetallePedido detalle : detalles) {
            for (Inventario inv : inventarios) {
                if (inv != null
                        && inv.getCodigoProducto().equals(detalle.getCodigoProducto())) {
                    inv.registrarEntrega(detalle.getCantidad());
                    break;
                }
            }
        }

        if (this.reserva != null) {
            this.reserva.completarEntrega();
        }
        this.entrega = new Entrega(this, fecha);
        this.estado = "ENTREGADO";
        return true;
    }
   protected double calcularSubtotal() {
        double subtotal = 0.0;
        for (DetallePedido detalle : detalles) {
            subtotal += detalle.getSubtotal();
        }
        return subtotal;
    }

    public double calcularTotal() {
        return calcularSubtotal();
    }

    public String mostrarResumen() {
        String resumen = codigoPedido
                + " | Cliente: " + cliente.getCodigoCliente() + " (" + cliente.getNombre() + ")"
                + " | Estado: " + estado
                + " | Items: " + detalles.size()
                + String.format(" | Total: S/ %.2f", calcularTotal());
        if (entrega != null) {
            resumen += " | Entregado: " + entrega.getFechaEntrega();
        }
        return resumen;
    }

    String getCodigoPedido() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
   
