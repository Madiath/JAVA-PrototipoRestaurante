/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author Usuario
 */
public class Cliente extends Usuario{

    private String nombre; 
    private String nombreCompleto;
    private String contrasenia;
    private PoliticaCobro politicaCobro;
    private boolean estaLogeado;

    
    
    public Cliente(String nombre, String contrasenia, String nombreCompleto,PoliticaCobro politicaCobro) {
        this.nombre = nombre;
        this.nombreCompleto = nombreCompleto;
        this.contrasenia = contrasenia;
        this.politicaCobro = politicaCobro;
    }
    
    
    
    
    public String getNombre() {
        return nombre;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getContrasenia() {
        return contrasenia;
    }

  
    
    public PoliticaCobro getPoliticaCobro() {
    return politicaCobro;
    }
    
    public void setPoliticaCobro(PoliticaCobro politica) {
    this.politicaCobro = politica;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    
    
    public void setEstaLogeado(boolean estaLogeado) {
        this.estaLogeado = estaLogeado;
    }

    public boolean isEstaLogeado() {
        return estaLogeado;
    }

  
    
    @Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Cliente other = (Cliente) obj;
    return nombre != null && nombre.equals(other.nombre);
}
    
}
