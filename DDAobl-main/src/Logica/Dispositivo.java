/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class Dispositivo {
    private String codigo;
    private Cliente cliente;
    private Servicio servicio;

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public Servicio getServicio() {
        return servicio;
    }
    
    public Dispositivo (){
    
    }
    
    public Dispositivo (String codigo, Cliente cliente) {
    this.codigo = codigo;
    this.cliente = cliente;
    }
    public String getCodigo(){
    return this.codigo;
    }
    public void setCliente (Cliente cliente) {
    this.cliente = cliente;
    }
    
    public Cliente getCliente()
    {
     return this.cliente;
    }
    
    
    @Override
    public boolean equals(Object o)
    {
          if (this == o) return true;
    if (o == null) return false; 
    if (getClass() != o.getClass()) return false; 
        
        
        Dispositivo aux = (Dispositivo)o;
        return aux.codigo.equals(this.codigo);
    }
    
    
    
}
