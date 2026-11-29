/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

/**
 *
 * @author fcag2
 */
public class Entrega {
    
    private final Pedido pedido;
    private final String fechaEntrega;

   
    public Entrega(Pedido pedido, String fecha) {
    if (pedido == null) {
        throw new IllegalArgumentException(
                "El pedido es obligatorio.");
    }
    if (fecha == null || fecha.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "La fecha de entrega es obligatoria.");
    }
    this.pedido = pedido;
    this.fechaEntrega = fecha.trim();
    }
    
    public String getCodigoPedido() {
    return pedido.getCodigoPedido();
    }
    
    public String getFechaEntrega() {
        return fechaEntrega;
    }
     @Override
    public String toString() {
        return "Entrega[" + super.toString() + ", fecha " + fechaEntrega + "]";
    }
}
