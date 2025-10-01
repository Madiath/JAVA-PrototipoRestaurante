/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controladores;

import Logica.Item;
import Logica.Pedido;
import java.util.ArrayList;

/**
 *
 * @author Lenovo
 */
public interface IVistaDispositivo {
 public void Login();   
 public void MostrarMensajeError(String mensaje);
 public void MostrarMensajeOk(String mensaje);

 public void cambiarTitulo(String nombreCompleto);

 public void agregarMensaje(String message);

 public void mostrarItems(ArrayList<Item> items);

 public void mostrarPedidos(ArrayList<Pedido> pedidos);

    public void setMontoTotal(String string);

    public void resetear();
}
