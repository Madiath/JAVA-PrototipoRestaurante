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
public class Item {
    private String nombre;
    private int precio;
    private ArrayList<Ingrediente> ingredientes;

   

 
    private Unidad unidad;
   

    private Categoria categoria;
    
    public Item(String nombre, int precio, ArrayList<Ingrediente> ingredientes, Unidad unidad, Categoria categoria) {
    this.nombre = nombre;
    this.precio = precio;
    this.ingredientes = ingredientes;
    this.unidad = unidad;
    this.categoria = categoria;
    }
    
    
    
        public Categoria getCategoria() {
        return categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public Unidad getUnidad() {
        return unidad;
    }
    
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public void setIngredientes(ArrayList<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void setUnidad(Unidad unidad) {
        this.unidad = unidad;
    }
    
    public void agregarIngrediente(Ingrediente i)
    {
       ingredientes.add(i);
    }
    
    
    
    
    @Override
    public String toString() {
        return nombre + "-" +"$"+precio;  
    }

    public boolean tieneStock() {
        boolean retorno = true;
        
        for(Ingrediente in : ingredientes)
        {
          if(in.getInsumo().getStockActual() <= 0)
          {
           retorno = false;
          }
        }
        
        return retorno;
    }

    public void actualizarStockIngredientes(boolean b) {
      
       
      for(Ingrediente in : ingredientes)
      {
         if(b)
         {
          in.sumarStock(in.getCantidad());
         }
         else
         {
           in.restarStock(in.getCantidad());
         }
      }
        
        
    }

    
    
    
    
    
    
}
