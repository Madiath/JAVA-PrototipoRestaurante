/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class SistemaDispositivo {
    private ArrayList<Dispositivo> dispositivos = new ArrayList<Dispositivo>();
    private ArrayList<Categoria> categorias = new ArrayList<Categoria>();

  
    
    
    public Dispositivo buscarDispositivo(String codigoDispositivo) {
    Dispositivo aux = new Dispositivo(codigoDispositivo, null);
    for(Dispositivo d: dispositivos) {
    if(d.equals(aux)){
    return d;
    }}  
    return null;
}
    
  public void asignarDispositivo(Cliente cliente) throws Exception {    
  Dispositivo  dispositivoLibre = null;
        
  //Vemos si ya esta logeado a un dispositivo
  for(Dispositivo d : dispositivos)
  {
    if(d.getCliente() != null)
    {
    if(d.getCliente().getNombre().equals(cliente.getNombre()))
   {
       throw new Exception("Ud. ya está identificado en otro dispositivo");
   }
    }  
    
  }
  //Verificamos sí hay un dispositivo disponible      
for(Dispositivo d : dispositivos)
{
if(d.getCliente() == null) 
{
 dispositivoLibre = d;
 d.setCliente(cliente);
 break;
}
}

if(dispositivoLibre == null)
{
 //Exception no encontro un dispositivo libre
 throw new ArithmeticException("No hay dispositivos disponibles actualmente");
}
}
      public Dispositivo getDispositivoCliente (Cliente cliente) {
    Dispositivo ret = null;
    for (Dispositivo d: dispositivos) {
     if(d.getCliente() != null)
    {
      if (d.getCliente().equals(cliente)) {
      ret = d;
   }
            
   }
}
        return ret;
}

    public void agregarDispositivo(String codigoId, Cliente c) {
        Dispositivo nuevoDispositivo = new Dispositivo(codigoId, c);
        dispositivos.add(nuevoDispositivo);
    }

    public ArrayList<Dispositivo> getDispositivos() {
        return dispositivos;
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    void agregarCategoria(String categoria) {
        Categoria nuevaCategoria = new Categoria(categoria);
        categorias.add(nuevaCategoria);
    }

    public Categoria obtenerCategoria(String nombre) {
        Categoria retorno = null;
        for(Categoria c : categorias)
        {
          if(c.getNombre().equals(nombre))
          {
              retorno = c;
          }
        }
        return retorno;
    }

    public void desocuparDispositivo(Cliente cliente) {
        for(Dispositivo d : dispositivos)
        {
          if(d.getCliente().equals(cliente))
          {
            d.setCliente(null);
            break;
          }
        }
    }

    public void procesarPedido(Pedido pedidoSeleccionado) {
       for(Dispositivo d : dispositivos)
       {
          if(d.getServicio() != null)
          {
            if(d.getServicio().getCliente().equals(pedidoSeleccionado.getCliente()))
         {
           d.getServicio().procesarPedido(pedidoSeleccionado);
         }
          } 
       }
    }

    public void finalizarPedido(Pedido pedidoSeleccionado) {
       for(Dispositivo d : dispositivos)
       {
          if(d.getServicio() != null)
          {
            if(d.getServicio().getCliente().equals(pedidoSeleccionado.getCliente()))
         {
           d.getServicio().finalizarPedido(pedidoSeleccionado);
         }
          } 
       }
    }

    public void entregarPedido(Pedido pedidoTomadoSeleccionado) {
        for(Dispositivo d : dispositivos)
       {
          if(d.getServicio() != null)
          {
            if(d.getServicio().getCliente().equals(pedidoTomadoSeleccionado.getCliente()))
         {
           d.getServicio().entregarPedido(pedidoTomadoSeleccionado);
         }
          } 
       }}

  


      
    
    }

