/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Excepciones.pedidoSInStockException;
import Excepciones.pedidoSinItemException;
import static Logica.Servicio.eventos.sinStock;
import Observador.Observable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class Servicio extends Observable {

    

    

    
 
  public enum eventos{sinStock, pedidoTomado, pedidoFinalizado, pedidoEntregado}
 private Cliente cliente;
 private int montoTotal;
  private  ArrayList<Pedido> pedidos = new ArrayList();
  private ArrayList<Item> itemsEliminados = new ArrayList();
   private Dispositivo dispositvo;
   private ArrayList<Pedido> pedidosFinalizados = new ArrayList();

   

    public Servicio(Dispositivo dispositvo) {
        this.dispositvo = dispositvo;
    }

   
    public Servicio() {
    }
    
    
     public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public void finalizarPedido(Pedido pedidoSeleccionado) {
         for(Pedido p : pedidos)
        {
            if(p.getFecha().equals(pedidoSeleccionado.getFecha()))
            {
              p = pedidoSeleccionado;
              pedidosFinalizados.add(p);
              break;
            }
        }
        avisar(eventos.pedidoFinalizado);
    }
    
    public void entregarPedido(Pedido pedido) {
        for(Pedido p : pedidos)
        {
            if(p.getFecha().equals(pedido.getFecha()))
            {
              p = pedido;
              break;
            }
        }
        avisar(eventos.pedidoEntregado); 
    }
    
    public void agregarPedidos (String comentario, Item item, Servicio servicio) throws Exception {
        if(item == null)
        {
          throw new pedidoSinItemException("Debe seleccionar un ítem");
        }
        
        Pedido ped = new Pedido(comentario,item,EstadoPedido.NoCONFIRMADO,null, cliente);
        ped.setServicio(servicio);
        pedidos.add(ped);
    }
    
    public void procesarPedido(Pedido pedidoSeleccionado) {
        for(Pedido p : pedidos)
        {
            if(p.getFecha().equals(pedidoSeleccionado.getFecha()))
            {
              p = pedidoSeleccionado;
              break;
            }
        }
        avisar(eventos.pedidoTomado);
    }

    
    
    public boolean okFinalizarServicio() {
        boolean ok = true;
        for(Pedido p : pedidos)
        {
          if(!p.getEstado().equals(EstadoPedido.Entregado))
          {
            ok = false;
          }
        }
        return ok;
    }
    
    
    
    public void borrarPedido(Pedido pedido) {
        pedidos.remove(pedido);
    }

    public boolean hayPedidosSinConfirmar() {
      boolean hayPedidos = false;
        
      for(Pedido p : pedidos)
      {
       if(p.getEstado().equals(EstadoPedido.NoCONFIRMADO))
       {
          hayPedidos = true;
       }
      }
      
        return hayPedidos;
    }

    public void VerificarStockPedidosSinConfirmar() throws  Exception  {
      
        
        for(Pedido p : pedidos)
      {
       if(p.getEstado().equals(EstadoPedido.NoCONFIRMADO) )
       {
          if(!p.getItem().tieneStock())
          {
              pedidos.remove(p);
            throw new pedidoSInStockException("Nos hemos quedado sin stock de " + p.getItem().getNombre() + " y no pudimos avisarte" +
"antes");
           
          }
       }
      }
     
    }
    
    
    
    public void verificarItemsSinStock()
    {
      for(Pedido p: pedidos)
      {
        if(p.getEstado().equals(EstadoPedido.NoCONFIRMADO))
        {
           if(!p.getItem().tieneStock())
        {
          itemsEliminados.add(p.getItem());
          pedidos.remove(p);
          avisar(sinStock); //Avisar que tiene que actualizar la tabla de pedidos y mostrar un error
        }
        }  
      }
    }
    
    

    public void ConfirmarPedidos() {
         for(Pedido p : pedidos)
      {
       if(p.getEstado().equals(EstadoPedido.NoCONFIRMADO))
       {
          p.setEstado(EstadoPedido.CONFIRMADO);
          p.setUnidadMostrar(p.getItem().getUnidad().getNombre());
          p.getItem().actualizarStockIngredientes( false);
       }
      }
    }
    
 
     public int getMontoTotalPedidos() {
       int  retorno = 0;
       for(Pedido p : pedidos)
       {
         retorno+=p.getItem().getPrecio();
       }
       return retorno;
    }
     
     
         public void obtenerMontoTotalPedidos() {
       int  monto = 0;
       for(Pedido p : pedidos)
       {
         monto+=p.getItem().getPrecio();
       }
       
     setMontoTotal(monto);  
     
    }
    
    
    
         
         
         
    public String finalizarServicio() {
    return cliente.getPoliticaCobro().detallesMontoFinal(this);
}

         
         
  public int obtenerCantPedidosProcesando() {
     int retorno = 0;
     
     for(Pedido p : pedidos) 
     {
      if(p.getEstado().equals(EstadoPedido.PROCESANDO))
      {
        retorno++;
      }
     }
     
     return retorno;
    }

    public Pedido getUltimoPedidoFinalizado() {
        return pedidosFinalizados.get(pedidosFinalizados.size() - 1);
    }
         
         
         
  
   public ArrayList<Pedido> getPedidosCofirmados() {
      ArrayList<Pedido> retorno = new  ArrayList();
      
      for(Pedido p : pedidos)
      {
        if(p.getEstado().equals(EstadoPedido.CONFIRMADO))
        {
          retorno.add(p);
        }
      }
      
      
      return retorno;
    }
  
  
    
    
     public ArrayList<Item> getItemsEliminados() {
        return itemsEliminados;
    }

      public Cliente getCliente() {
        return cliente;
    }
       public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
   
       
           public int getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(int montoTotal) {
        this.montoTotal = montoTotal;
    }
       
       
}
