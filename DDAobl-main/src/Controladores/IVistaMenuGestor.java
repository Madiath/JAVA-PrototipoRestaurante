/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controladores;

import Logica.Pedido;
import java.util.ArrayList;

/**
 *
 * @author Lenovo
 */
public interface IVistaMenuGestor {

    public void mostrarPedidosUnidad(ArrayList<Pedido> pedidos);

    public void mostrarPedidosTomados(ArrayList<Pedido> pedidos);
    
    public void MostrarMensajeError(String mensaje);
}
