/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.Arrays;
import java.util.Objects;

/**
 *
 * @author Usuario
 */
public enum EstadoPedido {
       NoCONFIRMADO(0, "Sin confirmar"),
    CONFIRMADO(1, "Confirmado"),
    PROCESANDO(2, "Procesando"),
    FINALIZADO(3,"Finalizado"),
    Entregado(4,"Entregado");

    private final int indice;
    private final String texto;

    EstadoPedido(int indice, String texto) {
        this.indice = indice;
        this.texto = texto;
    }

    public int getIndice() {
        return indice;
    }

    public String getTexto() {
        return texto;
    }

    public static EstadoPedido fromTexto(String texto) {
        return Arrays.stream(EstadoPedido.values())
                .filter(a -> Objects.equals(a.texto, texto))
                .findFirst()
                .orElse(null);
    }
}
