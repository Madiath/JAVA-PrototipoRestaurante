/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Gestor extends Usuario{
    private String nombre; 
    private String nombreCompleto;
    private String contrasenia;
    private boolean estaLogueado;
    private Unidad unidad;
    private ArrayList<Pedido> pedidos = new ArrayList<Pedido>();
    
    public Gestor (String nombre, String contrasenia, String nombreCompleto, Unidad unidad) {
       this.nombre = nombre;
        this.nombreCompleto = nombreCompleto;
        this.contrasenia = contrasenia;
        this.unidad = unidad;
    }
     public void agregarPedido(Pedido pedido) {
     pedidos.add(pedido);
     }
     
     
     
      public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void setEstaLogueado(boolean estaLogueado) {
        this.estaLogueado = estaLogueado;
    }

    public void setUnidad(Unidad unidad) {
        this.unidad = unidad;
    }

    public void setPedidos(ArrayList<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
    

    public String getNombre() {
        return nombre;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public boolean getEstaLogueado() {
        return estaLogueado;
    }
    
    public Unidad getUnidad() {
        return unidad;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public void actualizarPedido(Pedido pedidoTomadoSeleccionado) {
        for(Pedido p: pedidos) {
            if(p.getFecha().equals(pedidoTomadoSeleccionado.getFecha())){
                p = pedidoTomadoSeleccionado;
            }
        }
    }

    public boolean hayPedidosProcesandose() {
        boolean hay = false;
        for(Pedido p : pedidos)
        {
          if(p.getEstado().equals(EstadoPedido.PROCESANDO) || p.getEstado().equals(EstadoPedido.FINALIZADO))
          {
            hay = true;
          }
        }
        return hay;
    }
     
     
     
}
