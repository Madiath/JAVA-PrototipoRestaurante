/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class PoliticaCobroDeLaCasa implements PoliticaCobro{
    @Override
    public String detallesMontoFinal(Servicio servicio) {
        int montoFinal = 0;
        StringBuilder mensaje = new StringBuilder("Resumen del servicio:\n");

        for (Pedido p : servicio.getPedidos()) {
            String nombreItem = p.getItem().getNombre();
            int precio = p.getItem().getPrecio();
            mensaje.append("- ").append(nombreItem).append(": $").append(precio).append("\n");
            montoFinal += precio;
        }

        int descuento = Math.min(montoFinal, 500);
        montoFinal -= descuento;
        mensaje.append("Descuento De la casa ($500 de regalo): -$").append(descuento).append("\n");

        mensaje.append("Total a pagar: $").append(montoFinal);
        servicio.setMontoTotal(montoFinal);
        return mensaje.toString();
    }
}
