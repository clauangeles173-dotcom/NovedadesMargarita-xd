/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

/**
 *
 * @author fcag2
 */
public class Reserva {
    private final Pedido pedido;
    private String estado = "PENDIENTE";

    public Reserva(Pedido pedido) {
    if (pedido == null) {
        throw new IllegalArgumentException(
                "El pedido es obligatorio.");
    }
    this.pedido = pedido;
    }
    public String getCodigoPedido() {
    return pedido.getCodigoPedido();
    }
    public String getEstado() {
        return estado;
    }

    public boolean activar() {
        if (!"PENDIENTE".equals(estado)) {
            return false;
        }

        this.estado = "ACTIVA";
        return true;
    }

   
    public boolean liberar() {
        if (!"ACTIVA".equals(estado)) {
            return false;
        }

        this.estado = "LIBERADA";
        return true;
    }

   
    public boolean completarEntrega() {
        if (!"ACTIVA".equals(estado)) {
            return false;
        }

        this.estado = "COMPLETADA";
        return true;
    }
        @Override
    public String toString() {
        return "Reserva[" + super.toString() + ", estado " + estado + "]";
    }
   }
