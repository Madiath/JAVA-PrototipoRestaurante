/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inicio;

import Logica.Categoria;
import Logica.Fachada;
import Logica.Ingrediente;
import Logica.Insumo;
import Logica.PoliticaCobro;
import Logica.PoliticaCobroComun;
import Logica.PoliticaCobroDeLaCasa;
import Logica.PoliticaCobroFrecuente;
import Logica.PoliticaCobroPreferencial;
import Logica.Unidad;
import java.util.ArrayList;

/**
 *
 * @author Lenovo
 */
public class DatosPrueba {

    public static void cargar() {
        Fachada fachada = Fachada.getInstancia();
        
        // Clientes
        fachada.agregarCliente("p","p","Pedro Pascal", new PoliticaCobroPreferencial());
        fachada.agregarCliente("a","a","Ana Rodriguez", new PoliticaCobroFrecuente());
        fachada.agregarCliente("d","d","Diego Maradona", new PoliticaCobroComun());
        fachada.agregarCliente("m","m","Leo Messi", new PoliticaCobroDeLaCasa());
        
        // Dispositivos
        fachada.agregarDispositivo("1",null);
        fachada.agregarDispositivo("2",null);
        fachada.agregarDispositivo("3",null);
        
        // Unidades
        Unidad uni1 = new Unidad("Bar");
        Unidad uni2 = new Unidad("Cocina");
        Unidad uni3 = new Unidad("Barra de sushi");
        Unidad uni4 = new Unidad("Cafe");
        
        
        fachada.getSistemaAcceso().getUnidadesProcesadoras().add(uni1);
        fachada.getSistemaAcceso().getUnidadesProcesadoras().add(uni2);
        fachada.getSistemaAcceso().getUnidadesProcesadoras().add(uni3);
        fachada.getSistemaAcceso().getUnidadesProcesadoras().add(uni4);

        // Gestores
        fachada.agregarGestor("dc","dc","Dario Campalans",uni1);
        fachada.agregarGestor("jp","jp","Joaco Ponce",uni4);
        
        // Categorías
        fachada.agregarCategoria("Postres");
        fachada.agregarCategoria("Entradas");
        fachada.agregarCategoria("Bebidas");
        fachada.agregarCategoria("Vinos");
        fachada.agregarCategoria("Cafes");
        fachada.agregarCategoria("Platos principales"); // adicional
        fachada.agregarCategoria("Sushi");
        fachada.agregarCategoria("barra de sushi");

        Categoria c1= fachada.obtenerCategoria("Postres");
        Categoria c2= fachada.obtenerCategoria("Entradas");
        Categoria c3= fachada.obtenerCategoria("Bebidas");
        Categoria c4= fachada.obtenerCategoria("Vinos");
        Categoria c5= fachada.obtenerCategoria("Cafes");
        Categoria c6= fachada.obtenerCategoria("Platos principales");

        // Insumos
        Insumo leche = new Insumo("Leche", 10, 1);
        Insumo azucar = new Insumo("Azúcar", 5, 1);
        Insumo vainilla = new Insumo("Vainilla", 3, 1);
        Insumo huevo = new Insumo("Huevo", 12, 60);
        Insumo agua = new Insumo("Agua", 20, 100);
        Insumo pomelo = new Insumo("Jugo de pomelo", 5, 25);
        
        // Insumos adicionales
        Insumo carne = new Insumo("Carne", 10, 50);
        Insumo papas = new Insumo("Papas", 10, 40);
        Insumo pan = new Insumo("Pan", 10, 20);
        Insumo queso = new Insumo("Queso", 5, 15);
        Insumo jamon = new Insumo("Jamón", 5, 10);
        Insumo aceitunas = new Insumo("Aceitunas", 3, 30);
        Insumo cafe = new Insumo("Café", 10, 50);
        Insumo vino = new Insumo("Vino tinto", 10, 25);
        Insumo licor = new Insumo("Licor", 5, 10);
        Insumo mariscos = new Insumo("Mariscos",5, 10);
        
        // Ingredientes para Helado vainilla
        ArrayList<Ingrediente> ingHelado = new ArrayList<>();
        ingHelado.add(new Ingrediente(1, leche));
        ingHelado.add(new Ingrediente(1, azucar));
        ingHelado.add(new Ingrediente(1, vainilla));

        // Ingredientes para Flan
        ArrayList<Ingrediente> ingFlan = new ArrayList<>();
        ingFlan.add(new Ingrediente(2, leche));
        ingFlan.add(new Ingrediente(1, azucar));
        ingFlan.add(new Ingrediente(2, huevo));

        // Ingredientes para Agua
        ArrayList<Ingrediente> ingAgua = new ArrayList<>();
        ingAgua.add(new Ingrediente(1, agua));
        
        // Ingredientes para Salmon
        ArrayList<Ingrediente> ingSalmon = new ArrayList<>();
        ingSalmon.add(new Ingrediente(2, mariscos));

        // Ingredientes para Pomelo
        ArrayList<Ingrediente> ingPomelo = new ArrayList<>();
        ingPomelo.add(new Ingrediente(1, pomelo));

        // Ingredientes para Pan con jamón y queso
        ArrayList<Ingrediente> ingEntrada1 = new ArrayList<>();
        ingEntrada1.add(new Ingrediente(2, pan));
        ingEntrada1.add(new Ingrediente(1, jamon));
        ingEntrada1.add(new Ingrediente(1, queso));

        // Ingredientes para Aceitunas
        ArrayList<Ingrediente> ingEntrada2 = new ArrayList<>();
        ingEntrada2.add(new Ingrediente(5, aceitunas));

        // Ingredientes para Milanesa con papas
        ArrayList<Ingrediente> ingPrincipal1 = new ArrayList<>();
        ingPrincipal1.add(new Ingrediente(1, carne));
        ingPrincipal1.add(new Ingrediente(3, papas));

        // Ingredientes para Hamburguesa completa
        ArrayList<Ingrediente> ingPrincipal2 = new ArrayList<>();
        ingPrincipal2.add(new Ingrediente(1, carne));
        ingPrincipal2.add(new Ingrediente(2, pan));
        ingPrincipal2.add(new Ingrediente(1, queso));
        ingPrincipal2.add(new Ingrediente(1, jamon));

        // Ingredientes para Vino tinto
        ArrayList<Ingrediente> ingVino = new ArrayList<>();
        ingVino.add(new Ingrediente(1, vino));

        // Ingredientes para Café expreso
        ArrayList<Ingrediente> ingCafe = new ArrayList<>();
        ingCafe.add(new Ingrediente(1, cafe));

        // Ingredientes para Licor digestivo
        ArrayList<Ingrediente> ingLicor = new ArrayList<>();
        ingLicor.add(new Ingrediente(1, licor));

        // Items
        fachada.obtenerCategoria("Postres").agregarItem("Helado vainilla", 5, ingHelado, uni2, c1);
        fachada.obtenerCategoria("Postres").agregarItem("Flan", 5, ingFlan, uni2, c1);
        fachada.obtenerCategoria("Bebidas").agregarItem("Agua Mineral", 5, ingAgua, uni1, c3);
        fachada.obtenerCategoria("Bebidas").agregarItem("Pomelo", 5, ingPomelo, uni1, c3);
        fachada.obtenerCategoria("Sushi").agregarItem("Salmon", 2500, ingSalmon, uni3, c6);

        fachada.obtenerCategoria("Entradas").agregarItem("Pan con jamón y queso", 6, ingEntrada1, uni2, c2);
        fachada.obtenerCategoria("Entradas").agregarItem("Aceitunas", 4, ingEntrada2, uni1, c2);
        
        
        c6.agregarItem("Milanesa con papas", 12, ingPrincipal1, uni2, c6);
        c6.agregarItem("Hamburguesa completa", 10, ingPrincipal2, uni2, c6);
        c6.agregarItem("Salmon", 2500, ingSalmon, uni3, c6);

        fachada.obtenerCategoria("Vinos").agregarItem("Vino tinto", 15, ingVino, uni1, c4);
        fachada.obtenerCategoria("Cafes").agregarItem("Café expreso", 3, ingCafe, uni4, c5);
        fachada.obtenerCategoria("Bebidas").agregarItem("Licor digestivo", 8, ingLicor, uni1, c3);
        fachada.obtenerCategoria("barra de sushi").agregarItem("Salmon al horno",2500, ingSalmon, uni3, c6);

        // Gestores adicionales
        fachada.agregarGestor("l", "l", "Laura Lopez", uni1);
        fachada.agregarGestor("j", "j", "Javier Suarez", uni4);
        fachada.agregarGestor("mp", "mp", "Martina Pérez", uni3);
    }
}
