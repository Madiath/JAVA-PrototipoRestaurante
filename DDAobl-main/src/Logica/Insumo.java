/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class Insumo {
    private String nombre;
    private int stockMin;
    private int stockActual;

   

   
    public Insumo (String nombre, int stockMin, int stockActual) {
    this.nombre = nombre;
    this.stockMin = stockMin;
    this.stockActual = stockActual;
            }
    
    
     public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStockMin(int stockMin) {
        this.stockMin = stockMin;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }
    
     public String getNombre() {
        return nombre;
    }

    public int getStockMin() {
        return stockMin;
    }

    public int getStockActual() {
        return stockActual;
    }
    
}
