/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.EstadoPedido;
import Logica.Fachada;
import Logica.Gestor;
import Logica.Pedido;
import Logica.Servicio;
import Logica.Unidad;
import Observador.Observable;
import Observador.Observador;
import java.util.ArrayList;
import vistasCliente.vistaDispositivo;
import vistasGestor.menuGestor;

/**
 *
 * @author Lenovo
 */
public class ControladorMenuGestor implements Observador {
    private IVistaMenuGestor vista; 
    private Fachada fachada;
    private Gestor gestor;
    private Pedido pedidoSeleccionado;
    private Pedido pedidoTomadoSeleccionado;
    
    public ControladorMenuGestor(IVistaMenuGestor vista, Gestor gestor)
    {
      this.vista = vista;
      this.gestor = gestor;
      this.fachada = Fachada.getInstancia();
      this.gestor.getUnidad().agregarObservador(this);
      
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if(evento.equals(Unidad.eventos.nuevoPedido))
        {
          vista.mostrarPedidosUnidad(gestor.getUnidad().getPedidos());
        }
        if(evento.equals(Unidad.eventos.seEliminoPedido))
        {
          vista.mostrarPedidosUnidad(gestor.getUnidad().getPedidos());
        }
        
    }

    public ArrayList<Pedido> mostrarPedidosNoProcesados() {
        return gestor.getUnidad().getPedidos();
    }

    public void tomarPedido() {
        
        if(pedidoSeleccionado == null)
        {
          vista.MostrarMensajeError("Debe seleccionar un pedido");
          return;
        }
        
        //Implementar
        //Cambiar el estado del pedido a procesando
        pedidoSeleccionado.setEstado(EstadoPedido.PROCESANDO);
        //Cambiar el gestor
        pedidoSeleccionado.setGestor(gestor);
        pedidoSeleccionado.setGestorMostrar(gestor.getNombre());
        //agregar a la lista de pedidos de gestor
        gestor.agregarPedido(pedidoSeleccionado);
        //eliminar de unidad y avisar
        fachada.getSistemaAcceso().borrarPedidoUnidad(gestor.getUnidad(), pedidoSeleccionado);
        //mostrar en la tabla la lista de pedidos del cliente que se esta procesando su pedido
        fachada.getSistemaDispositivo().procesarPedido(pedidoSeleccionado);
        pedidoSeleccionado = null;
        //mostrar pedidos tomados tabla
        vista.mostrarPedidosTomados(gestor.getPedidos());
    }

    public void setPedidoSeleccionado(Object pedido) {
        pedidoSeleccionado = (Pedido)pedido;
    }
    
    public void setPedidoTomadoSeleccionado(int pedido) {
        pedidoTomadoSeleccionado = gestor.getPedidos().get(pedido);
    }

    public void finalizarPedido() {
        if(pedidoTomadoSeleccionado== null) {
        vista.MostrarMensajeError("Debe seleccionar un pedido");
        return ;
} 
        if(pedidoTomadoSeleccionado.getEstado().equals(EstadoPedido.FINALIZADO)){
        vista.MostrarMensajeError("El pedido ya está finalizado");
        return;
        }
        if(pedidoTomadoSeleccionado.getEstado().equals(EstadoPedido.Entregado)){
        vista.MostrarMensajeError("El pedido ya está entregado");
        return;
        }
        
        pedidoTomadoSeleccionado.setEstado(EstadoPedido.FINALIZADO);
        gestor.actualizarPedido(pedidoTomadoSeleccionado);
        vista.mostrarPedidosTomados(gestor.getPedidos());
        fachada.getSistemaDispositivo().finalizarPedido(pedidoTomadoSeleccionado);
        
        }
    
    
    //public void entregarPedido(){
      // pedidoTomadoSeleccionado.setEstado(EstadoPedido.Entregado);
       //vistaDispositivo.agregarMensaje("El pedido ya está entregado");
    //}

    public void entregarPedido() {
        if(pedidoTomadoSeleccionado== null) {
        vista.MostrarMensajeError("Debe seleccionar un pedido");
        return ;
} 
        if(pedidoTomadoSeleccionado.getEstado().equals(EstadoPedido.PROCESANDO)){
        vista.MostrarMensajeError("El pedido tiene que estar finalizado");
        return;
        }
        if(pedidoTomadoSeleccionado.getEstado().equals(EstadoPedido.Entregado)){
        vista.MostrarMensajeError("El pedido ya está entregado");
        return;
        }
        pedidoTomadoSeleccionado.setEstado(EstadoPedido.Entregado);
        gestor.actualizarPedido(pedidoTomadoSeleccionado);
        vista.mostrarPedidosTomados(gestor.getPedidos());
        fachada.getSistemaDispositivo().entregarPedido(pedidoTomadoSeleccionado);
        }

    
    
    //MM
    public boolean logout() {
        
        if(gestor.hayPedidosProcesandose())
        {
           vista.MostrarMensajeError("Tiene pedidos pendientes");
           return true;
        }
        
        
        gestor.getUnidad().quitarObservador(this);
        gestor.setEstaLogueado(false);
        return false;
    }
    
    
}
