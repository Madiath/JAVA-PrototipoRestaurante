/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inicio;

/**
 *
 * @author Lenovo
 */
public class Inicio {
      public static void main(String[] args) {
        
        //Llamar a la carga de datos y a las pruebas iniciales
        DatosPrueba.cargar();
        //Inicar la IU
        InicioVista v =  new InicioVista(); 
        v.setVisible(true);
    }
}
