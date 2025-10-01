/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Observador.Observable;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Unidad extends Observable {   
      public enum eventos{nuevoPedido,seEliminoPedido}
    
    
    private String nombre;
    ArrayList<Pedido> pedidos = new ArrayList();
    ArrayList<Gestor> gestores =  new ArrayList();
    ArrayList<Item> items =  new ArrayList();

    
    
    
    
    public Unidad() {
    }
    
     public Unidad(String nombre) {
         this.nombre = nombre;
    }
    
     
     
     
     public void agregarPedido(Pedido p) {
     
         if(!pedidos.contains(p))
         {
           pedidos.add(p);
     avisar(eventos.nuevoPedido);
         }
    }
     
     void borrarPedido(Pedido pedidoSeleccionado) {
          if(pedidos.contains(pedidoSeleccionado))
         {
           pedidos.remove(pedidoSeleccionado);
           avisar(eventos.seEliminoPedido);
         }
    }
     
     
     
    
    public String getNombre() {
        return nombre;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public ArrayList<Gestor> getGestores() {
        return gestores;
    }

    public ArrayList<Item> getItems() {
        return items;
    }
    
     @Override
    public String toString() {
        return nombre;  
    }
    
    
}
