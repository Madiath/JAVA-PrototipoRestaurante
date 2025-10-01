/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class PoliticaCobroPreferencial implements PoliticaCobro{
    @Override
    public String detallesMontoFinal(Servicio servicio) {
    int montoFinal = 0;
        StringBuilder mensaje = new StringBuilder("Resumen del servicio:\n");

        for (Pedido p : servicio.getPedidos()) {
            String nombreItem = p.getItem().getNombre();
            int precio = p.getItem().getPrecio();

            if (nombreItem.equalsIgnoreCase("Agua Mineral")) {
                mensaje.append("- ").append(nombreItem).append(": invitación de la casa (Preferencial)\n");
            }
            else
            {
              montoFinal += precio;
            }
            mensaje.append("- ").append(nombreItem).append(": $").append(precio).append("\n");
        
    }
        if (montoFinal > 2000) {
            int descuento = (int)(montoFinal * 0.05);
            montoFinal -= descuento;
            mensaje.append("Descuento Preferencial (5% por superar $2000): -$").append(descuento).append("\n");
        }

        mensaje.append("Total a pagar: $").append(montoFinal);
        servicio.setMontoTotal(montoFinal);
        return mensaje.toString();
    }
}
