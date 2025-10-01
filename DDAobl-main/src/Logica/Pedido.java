/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Usuario
 */
public class Pedido {
    private Item item;
    private Categoria categoria;
    private String comentario;
    private EstadoPedido estado;
    private Gestor gestor;
    private String gestorMostrar;
    private Unidad unidad;
    private String unidadMostrar;
    private LocalDateTime fecha;
    private Cliente cliente; //n
    private Servicio servicio;

    public Pedido() {
    }

    public Pedido(String comentario, Item item,EstadoPedido estado, Gestor gestor, Cliente cliente) {
        this.item = item;
        this.categoria = item.getCategoria();
        this.unidad = item.getUnidad();
        this.comentario = comentario;
        this.estado = estado;
        this.gestor = gestor;
        this.unidadMostrar = "-";
        this.gestorMostrar ="-";
        this.fecha = LocalDateTime.now();
        this.cliente  = cliente;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

   public void setServicio(Servicio servicio) {
       this.servicio = servicio;
   }
   
   public Servicio getServicio() {
       return this.servicio;
   }

    public Item getItem() {
        return item;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    
    public String getComentario() {
        return comentario;
    }
    
     public Unidad getUnidad() {
        return unidad;
    }
    
    
     public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
     
     public void setGestor(Gestor gestor) {
        this.gestor = gestor;
    }
    
     
    
     public Gestor getGestor() {
        return gestor;
    }
     
      public Cliente getCliente() {
        return cliente;
    }
   
     
         public EstadoPedido getEstado() {
        return estado;
    }

       public void setUnidadMostrar(String unidadMostrar) {
        this.unidadMostrar = unidadMostrar;
    }

    public String getUnidadMostrar() {
        return unidadMostrar;
    }
    
    public LocalDateTime getFecha() {
        return fecha;
    }

    
    
    public void setGestorMostrar(String gestorMostrar) {
        this.gestorMostrar = gestorMostrar;
    }

    public String getGestorMostrar() {
        return gestorMostrar;
    }
     
     public String mostrarEstado()
     {
      return estado.getTexto();
     }
    
     @Override
    public String toString()
    {
         DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fechaFormateada = fecha.format(formato);
        
        
        return item.getNombre()+"-"+"Cliente: "+cliente.getNombre()+"-"+fechaFormateada;
    }
     
         @Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Pedido other = (Pedido) obj;
    return  this.fecha.equals(other.getFecha());
}
   
}
