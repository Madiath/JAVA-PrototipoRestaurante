/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Excepciones.camposVaciosException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class SistemaAcceso {
    private ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    private ArrayList<Gestor> gestores = new ArrayList<Gestor>();
    private ArrayList<Servicio> servicios = new ArrayList<Servicio>();
    private ArrayList<Unidad> unidadesProcesadoras = new ArrayList<Unidad>();

    
    
    

    public Usuario loging(String nombre, String contrasenia) throws camposVaciosException
    {
       if(nombre == null || contrasenia == null)
        {
         throw new camposVaciosException("No se admiten campos vacios");
        }
        else if(nombre.isBlank() || contrasenia.isBlank())
        {
          throw new camposVaciosException("No se admiten campos vacios");
        }
       
       for(Cliente c : clientes)
       {
         if (c.getNombre().equals(nombre) && c.getContrasenia().equals(contrasenia)) {
                //sesionActual = new Sesion(u);
                //return sesionActual;
                System.out.println(c.getNombreCompleto());
                return c; 
            }
       }
       
       
       for(Gestor g : gestores)
       {
         if (g.getNombre().equals(nombre) && g.getContrasenia().equals(contrasenia)) {
                //sesionActual = new Sesion(u);
                //return sesionActual;
                System.out.println(g.getNombreCompleto());
                return g; 
            }
       }
       
       
       return null;
    }
    
    
    
    /*
    public Cliente login(String nombre, String contrasenia) {
       
        if(nombre == null || contrasenia == null)
        {
         throw new ArithmeticException("No se admiten campos vacios");
        }
        else if(nombre.isBlank() || contrasenia.isBlank())
        {
          throw new ArithmeticException("No se admiten campos vacios");
        }
        
        
        for (Cliente c : clientes) {
            if (c.getNombre().equals(nombre) && c.getContrasenia().equals(contrasenia)) {
                //sesionActual = new Sesion(u);
                //return sesionActual;
                System.out.println(c.getNombreCompleto());
                return c; 
            }
        }
        System.out.println("Credenciales incorrectas.");
        return null;
    }
*/
   // public Sesion loginGestor(String nombre, String contrasenia) {
   //     for (Usuario u : usuarios) {
    //        if (u instanceof Gestor && u.getNombre().equals(nombre) && u.verificarContrasenia(contrasenia)) {
    //            sesionActual = new Sesion(u);
     //           return sesionActual;
     //       }
     //   }
      //  throw new RuntimeException("Credenciales incorrectas o usuario no es gestor.");
  //  }

    

    void agregarCliente(String nombre, String pass, String nombreCompleto, PoliticaCobro politicaCobro) {
       Cliente nuevoCliente = new Cliente(nombre,pass,nombreCompleto,politicaCobro);
       
       clientes.add(nuevoCliente);
    }
    
    void agregarGestor(String nombre, String pass, String nombreCompleto, Unidad uni) {
      Gestor nuevoGestor = new Gestor(nombre,pass,nombreCompleto,uni);
      
      gestores.add(nuevoGestor);
    }
    
    
    
    public void agregarServicio(Servicio serv)
    {
      servicios.add(serv);
    }
    
    

    public void borrarPedido(Pedido pCopia) { 
        for(Gestor g : gestores)
        {
          if(g.getUnidad().equals(pCopia.getUnidad()))
          {
              g.getUnidad().getPedidos().remove(pCopia);
          }
        }
    }
    
    public ArrayList<Unidad> getUnidadesProcesadoras() {
        return unidadesProcesadoras;
    }
 
    

    public void avisarStockItem(Servicio se) {
       //1)Recorro los servicios 2)verifico sí hay algun item de pedido que no tenga suficiente stock 3) elimino ese pedido y aviso
        for(Servicio s : servicios)
       {
           if(!s.getCliente().equals(se.getCliente()))
           {
               s.verificarItemsSinStock();
           }
         
       }
    }

    public void agregarPedido(ArrayList<Pedido> pedidosConfirmados) {
        for(Pedido p : pedidosConfirmados)
        {
          for(Unidad u : unidadesProcesadoras)
          {
            if(p.getUnidad().equals(u))
            {
              u.agregarPedido(p);
            }
          }
        }
    }

    public void borrarPedidoUnidad(Unidad unidad, Pedido pedidoSeleccionado) {
        for(Unidad u : unidadesProcesadoras)
          {
            if(unidad.equals(u))
            {
              u.borrarPedido(pedidoSeleccionado);
            }
          }
    }

    
    
    
    public void cambiarPoliticaCobro(Cliente c, PoliticaCobro p)
    {
       c.setPoliticaCobro(p);
       for(Cliente cli : clientes)
       {
         if(c.equals(cli))
         {
           cli = c;
         }
       } 
    }
    
    
    
    
}
