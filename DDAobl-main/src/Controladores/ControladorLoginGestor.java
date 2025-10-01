/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.Fachada;
import Logica.Gestor;
import vistasGestor.loginGestor;
import vistasGestor.menuGestor;

/**
 *
 * @author Lenovo
 */
public class ControladorLoginGestor {
    private Fachada fachada = Fachada.getInstancia();
    private loginGestor vista;
    
    public ControladorLoginGestor(loginGestor vista)
    {
      this.vista = vista;
    }

    public void login(String nombre, String password) {
        try
        {
           Gestor gestor = (Gestor) fachada.getSistemaAcceso().loging(nombre, password);
           
           //verificamos sí existe
           if(gestor == null)
           {
             vista.MostrarMensajeError("Credenciales Incorrectas");
             return;
           }
           
           //verificamos sí esta logueado
           if(gestor.getEstaLogueado())
           {
              vista.MostrarMensajeError("Acceso denegado. El usuario ya está logueado");
              return;
           }
           
           gestor.setEstaLogueado(true);
           
           menuGestor menuVista = new menuGestor(gestor);
           menuVista.setVisible(true);
           
        }
        catch(Exception ex)
        {
           vista.MostrarMensajeError(ex.getMessage());
        }
    }
    
    
}
