/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.List;

/**
 *
 * @author Usuario
 */
public class PoliticaCobroComun implements PoliticaCobro{
     @Override
    public String detallesMontoFinal(Servicio servicio) {
        StringBuilder resumen = new StringBuilder();
        for (Pedido p : servicio.getPedidos()) {
            resumen.append("- ").append(p.getItem().getNombre())
                   .append(": $").append(p.getItem().getPrecio()).append("\n");
        }
        return resumen.toString();
    }
}
