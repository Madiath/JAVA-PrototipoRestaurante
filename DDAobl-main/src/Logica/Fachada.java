/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Observador.Observable;
import java.util.ArrayList;
import java.util.List;
import java.lang.String;

/**
 *
 * @author Usuario
 */
public class Fachada {
    
  
    
    
    private SistemaAcceso sistemaAcceso = new SistemaAcceso();
    private static Fachada instancia = new Fachada();
    private SistemaDispositivo sistemaDispositivo= new SistemaDispositivo();

    

    
    public static Fachada getInstancia(){
    return instancia;
    }

    public SistemaAcceso getSistemaAcceso(){
    return sistemaAcceso;
    }


    

    public SistemaDispositivo getSistemaDispositivo() {
        return sistemaDispositivo;
    }

    public void agregarCliente(String nombre, String pass, String nombreCompleto,PoliticaCobro politicaCobro) {
        sistemaAcceso.agregarCliente(nombre,pass,nombreCompleto, politicaCobro);
    }

    public void agregarDispositivo(String codigoId, Cliente c) {
        sistemaDispositivo.agregarDispositivo(codigoId, c);
    }

    public void agregarCategoria(String categoria) {
        sistemaDispositivo.agregarCategoria(categoria);
    }

    public Categoria obtenerCategoria(String nombre) {
      Categoria retorno = sistemaDispositivo.obtenerCategoria(nombre);
      return retorno;
    }

    public void agregarGestor(String nombre, String pass, String nombreCompleto, Unidad uni) {
      sistemaAcceso.agregarGestor( nombre,  pass,  nombreCompleto,  uni);
    }

    public void agregarPedidos(ArrayList<Pedido> pedidosConfirmados) {
        sistemaAcceso.agregarPedido(pedidosConfirmados);
    }
    
   
    

}
