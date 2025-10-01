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
public class Categoria {
    private String nombre;
    private ArrayList<Item> items = new ArrayList();

    
    public Categoria(String nombre) {
    this.nombre = nombre;
    }
    
    
     @Override
    public String toString() {
        return nombre; 
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Item> getItems() {
        return items;
    }
    
    public ArrayList<Item> getItemsConStock()
    {
      ArrayList<Item> retorno = new ArrayList();
      
      for(Item i : items)
      {
        if(i.tieneStock())
        {
           retorno.add(i);
        }
      }
      
      return retorno;
    }
    
    

    public void agregarItem(String nombre,int precio, ArrayList<Ingrediente> ingredientes,Unidad un, Categoria categoria) {
      Item nuevoItem = new Item(nombre,precio,ingredientes,un, categoria);
      items.add(nuevoItem);
    }

 



    
    
}
