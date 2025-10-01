/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Excepciones.pedidoSInStockException;
import Logica.Categoria;
import Logica.Cliente;
import Logica.Dispositivo;
import Logica.EstadoPedido;
import Logica.Fachada;
import Logica.Item;
import Logica.Pedido;
import Logica.Servicio;
import Observador.Observable;
import Observador.Observador;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import vistasCliente.vistaDispositivo;

/**
 *
 * @author Usuario
 */
public class ControladorCliente implements Observador {
    private IVistaDispositivo vista;
    private Fachada fachada = Fachada.getInstancia();
    private Dispositivo dis = new Dispositivo();
    private Cliente hayCliente = null; 
     private Item item;
    private int pedidoPosSeleccionado;
    private boolean hayUnPedidoSeleccionado;
    
    
    public ControladorCliente(IVistaDispositivo vista) {
        this.vista = vista;
    }
    
   
    
    
    
     public void login(String nombreCliente, String contrasenia) {
        try{
            
            //Encontramos al cliente
        Cliente cliente = (Cliente) fachada.getSistemaAcceso().loging(nombreCliente,contrasenia);
        
        if(cliente == null)
        {
          vista.MostrarMensajeError("Credenciales incorrectas");
          vista.agregarMensaje("Credenciales incorrectas");
          return;
        }
        
        if(hayCliente != null)
        {
            if(hayCliente.equals(cliente))
        {
          vista.MostrarMensajeError("Debe primero finalizar el servicio actual");
          vista.agregarMensaje("Debe primero finalizar el servicio actual");
          return;
        }
        
        }
        
       //Asignamos un dispositivo no ocupado al cliente
       fachada.getSistemaDispositivo().asignarDispositivo(cliente);
       hayCliente = cliente;
        
        
        //Cambiamos el titulo del dispositivo 
        vista.cambiarTitulo("Realizar Pedidos"+" - "+cliente.getNombreCompleto());
        
        //agregamos dispositivo al dispositivo y le agregamos un cliente y un servicio
        Dispositivo dispositivo = fachada.getSistemaDispositivo().getDispositivoCliente(cliente);
        dis = dispositivo;
        Servicio nuevoServicio = new Servicio();
        
        nuevoServicio.setCliente(cliente);
        //Agrego un observable en servicio
        nuevoServicio.agregarObservador(this);
        
        //Agrego a nuestro dispositivo
        dis.setServicio(nuevoServicio);
 
        //Agrego a la lista de servicios
        fachada.getSistemaAcceso().agregarServicio(nuevoServicio);
        
        //Mostrar mensaje de ok 
        vista.MostrarMensajeOk("Se a podido identificar correctamente");
        }catch(Exception ex){
         //Mostrar mensaje de error sí algo no ocurrio bien
         vista.MostrarMensajeError(ex.getMessage());
         vista.agregarMensaje(ex.getMessage());
        }
    }

    public void mostrarItems(Object categoria) {
     
        Categoria cat = (Categoria) categoria;
        ArrayList<Item> items = cat.getItemsConStock(); 
        vista.mostrarItems(items);
           
    }

    public ArrayList<Categoria> mostrarCategorias() {
      ArrayList<Categoria> retorno = fachada.getSistemaDispositivo().getCategorias();
      return retorno;
    }

    public void setItemSeleccionado(Object item) {
     this.item = (Item) item;
    }

    public void agregarPedido(String comentario) {
        try{
        if(dis.getCliente() == null) {
           vista.MostrarMensajeError("Debe identificarse antes de realizar pedidos");
           vista.agregarMensaje("Debe identificarse antes de realizar pedidos");
           return;
        }
        
       
        
        
        
        //Agregar a servicio
        dis.getServicio().agregarPedidos(comentario, item, dis.getServicio());
        
        
        dis.getServicio().obtenerMontoTotalPedidos();
      
        
        vista.mostrarPedidos(dis.getServicio().getPedidos());
        
        vista.setMontoTotal(Integer.toString(dis.getServicio().getMontoTotal()));
        
        } catch(Exception ex){
          vista.MostrarMensajeError(ex.getMessage()); 
          vista.agregarMensaje(ex.getMessage());
        }
    }

    public void setPedidoSeleccionado(int fila) {
      pedidoPosSeleccionado = fila;
      hayUnPedidoSeleccionado = true;
    }

    public void eliminarPedido() {
       try
       {
           
           if(dis.getCliente() == null)
           {
            vista.MostrarMensajeError("Debe identificarse antes de eliminar pedidos");
            vista.agregarMensaje("Debe identificarse antes de eliminar pedidos");
            return;
           }
           
           if(!hayUnPedidoSeleccionado)
           {
             vista.MostrarMensajeError("Debe seleccionar un pedido");
             vista.agregarMensaje("Debe seleccionar un pedido");
             return;
           }
           
           hayUnPedidoSeleccionado = false;
           
            //Obtengo la copia del pedido para poder borrarlo
            Pedido pedido = dis.getServicio().getPedidos().get(pedidoPosSeleccionado);
         
           
            
            if(pedido.getEstado().equals(EstadoPedido.PROCESANDO))
            {
               vista.MostrarMensajeError("Un poco tarde…Ya estamos elaborando este pedido!");
               vista.agregarMensaje("Un poco tarde…Ya estamos elaborando este pedido!");
               return;
            }
            
            
           
            //Borrar de servicio
            dis.getServicio().borrarPedido(pedido);
         
            dis.getServicio().obtenerMontoTotalPedidos();
            vista.setMontoTotal(Integer.toString(dis.getServicio().getMontoTotal()));
            
            if(pedido.getEstado().equals(EstadoPedido.CONFIRMADO))
            {
                  //Reintegrar al stock
                  pedido.getItem().actualizarStockIngredientes(true);
                
                  //Borrar de gestores
                  fachada.getSistemaAcceso().borrarPedido(pedido);
                  //Deberia avisar a gestor que se borro un pedido y mostrar nuevamente la lista de pedidos de unidad
            }
            
            vista.mostrarPedidos(dis.getServicio().getPedidos());
       }
       catch(Exception ex)
       {
            vista.MostrarMensajeError(ex.getMessage()); 
          vista.agregarMensaje(ex.getMessage());
       }
    }

    
    
    public void confirmarPedido() {
        try
        {
          if(dis.getCliente() == null)
           {
            vista.MostrarMensajeError("Debe identificarse antes de confirmar pedidos");
            vista.agregarMensaje("Debe identificarse antes de confirmar pedidos");
            return;
           }
          
          
            //Verifico sí hay pedidos para confirmar
            boolean v = dis.getServicio().hayPedidosSinConfirmar();
          
            if(!v)
            {
             vista.MostrarMensajeError("“No hay pedidos nuevos”");
             vista.agregarMensaje("“No hay pedidos nuevos”");
            }
            
           
            //verificar pedidos sin stock
            dis.getServicio().VerificarStockPedidosSinConfirmar();
          
            //Confirmar pedidos
            dis.getServicio().ConfirmarPedidos();
            
            vista.mostrarPedidos(dis.getServicio().getPedidos());
            
            //avisar al resto de usuarios
            fachada.getSistemaAcceso().avisarStockItem(dis.getServicio());
            
            
            ArrayList<Pedido> pedidosConfirmados = dis.getServicio().getPedidosCofirmados();
            //avisar a los gestores, agregar pedido y avisar de que actualizen la tabla
            fachada.agregarPedidos(pedidosConfirmados);
            
        }
        catch(pedidoSInStockException ex)
        {
            
              vista.MostrarMensajeError(ex.getMessage()); 
            vista.agregarMensaje(ex.getMessage());
          vista.mostrarPedidos(dis.getServicio().getPedidos());
        }
        catch(Exception ex)
        {
            if(ex.getMessage() != null)
            {
             vista.MostrarMensajeError(ex.getMessage()); 
            vista.agregarMensaje(ex.getMessage());
            }
        }
        
              
    }
    
    
    @Override
    public void actualizar(Object evento, Observable origen) {
       
        
        if(evento.equals(Servicio.eventos.sinStock))
        {
          ArrayList<Item> items =  dis.getServicio().getItemsEliminados();
          
          for(Item i : items)
          {
            vista.MostrarMensajeError("Lo sentimos, nos hemos quedado sin stock de  " + i.getNombre()
+ " por lo que lo hemos quitado el pedido del servicio");
          }
          
          vista.mostrarPedidos(dis.getServicio().getPedidos());
          
          
           dis.getServicio().obtenerMontoTotalPedidos();
            vista.setMontoTotal(Integer.toString(dis.getServicio().getMontoTotal()));
        }
        
        if(evento.equals(Servicio.eventos.pedidoTomado))
        {
          vista.mostrarPedidos(dis.getServicio().getPedidos());
        }
        if(evento.equals(Servicio.eventos.pedidoFinalizado))
        {
          vista.mostrarPedidos(dis.getServicio().getPedidos());
          vista.MostrarMensajeOk("El pedido" + dis.getServicio().getUltimoPedidoFinalizado().toString() + " ya está finalizado");
        }
        if(evento.equals(Servicio.eventos.pedidoEntregado)){
          vista.mostrarPedidos(dis.getServicio().getPedidos());
          
        }
        
    }

    public void finalizarServicio() { 
        
        try
        {
         if(dis.getCliente() == null)
           {
            vista.MostrarMensajeError("Debe identificarse antes de finalizar servicio");
            vista.agregarMensaje("Debe identificarse antes de finalizar servicio");
            return;
           }
        
        if(!dis.getServicio().getPedidos().isEmpty())
        {
            if(dis.getServicio().hayPedidosSinConfirmar())
            {
              vista.MostrarMensajeError("Tienes pedidos sin confirmar!");
            vista.agregarMensaje("Tienes pedidos sin confirmar!");
           
            }
            
            
            int cntPedidosProcesando = dis.getServicio().obtenerCantPedidosProcesando();
            
            if(cntPedidosProcesando != 0)
            {
                vista.MostrarMensajeError("¡Tienes " +cntPedidosProcesando+" pedidos en proceso, recuerda ir a retirarlos!");
                vista.agregarMensaje("¡Tienes " +cntPedidosProcesando+" pedidos en proceso, recuerda ir a retirarlos!"); 
            } 
            
            
                if(dis.getServicio().okFinalizarServicio())
                {
                String mensaje = dis.getServicio().finalizarServicio();
           
           vista.agregarMensaje(mensaje);
           
           //Eliminar usuario de dispositivo
           fachada.getSistemaDispositivo().desocuparDispositivo(dis.getServicio().getCliente());
           hayCliente = null;
           //Eliminar servicio    
           dis.setServicio(null);
           //Cambiar el Titulo
           vista.cambiarTitulo("");
           vista.MostrarMensajeOk("pago realizado"+ mensaje);
           vista.resetear();
            
         
                }
                    
                
            
        }
        }
         catch(Exception ex)
        {
            if(ex.getMessage() != null)
            {
             vista.MostrarMensajeError(ex.getMessage()); 
            vista.agregarMensaje(ex.getMessage());
            }
        }
       
    }

    
    
    
}
