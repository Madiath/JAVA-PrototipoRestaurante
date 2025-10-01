/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class Ingrediente {
    private int cantidad;
    private Insumo insumo;

 

  
    public Ingrediente (int cantidad, Insumo insumo) {
     this.cantidad = cantidad;
     this.insumo = insumo;
    }
    
  
    
      public Insumo getInsumo() {
        return insumo;
    }

    public void sumarStock(int cantidad) {
        System.out.println("Stock Actual " + insumo.getNombre() + insumo.getStockActual());
        insumo.setStockActual(insumo.getStockActual() + cantidad);
        System.out.println("Se sumo stock " + insumo.getNombre() +  insumo.getStockActual());
    }

    public void restarStock(int cantidad) {
        System.out.println("Stock Actual " + insumo.getNombre() +  insumo.getStockActual());
        insumo.setStockActual(insumo.getStockActual() - cantidad);
        System.out.println("Se resto stock " + insumo.getNombre() +  insumo.getStockActual());
    }
    
    
    
       public int getCantidad() {
        return cantidad;
    }
    
}
