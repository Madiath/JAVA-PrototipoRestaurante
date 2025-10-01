/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class PoliticaCobroFrecuente implements PoliticaCobro{
    @Override
    public String detallesMontoFinal(Servicio servicio) {
    int montoFinal = 0;
        StringBuilder mensaje = new StringBuilder("Resumen del servicio:\n");

        for (Pedido p : servicio.getPedidos()) {
            String nombreCategoria = p.getItem().getCategoria().getNombre();
            String nombreItem = p.getItem().getNombre();
            int precio = p.getItem().getPrecio();

            if (nombreCategoria.equalsIgnoreCase("Cafes")) {
                mensaje.append("- ").append(nombreItem).append(": invitación de la casa (Frecuente)\n");
                mensaje.append("- ").append(nombreItem).append(": $").append(precio).append("\n");
                montoFinal += 0;
            } else {
            mensaje.append("- ").append(nombreItem).append(": $").append(precio).append("\n");
            montoFinal += precio;
            }

            
        }

        mensaje.append("Total a pagar: $").append(montoFinal);
        servicio.setMontoTotal(montoFinal);
        return mensaje.toString();
    }
}
