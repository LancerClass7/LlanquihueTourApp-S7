/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mapache
 */
public class GestorServicios {
    private List<ServicioTuristico> listaServicios;

    public GestorServicios() {
        this.listaServicios = new ArrayList<>();
        cargarServiciosIniciales();
    }

    /**
     * Carga en la lista al menos cinco objetos combinando instancias de las distintas subclases.
     */
    private void cargarServiciosIniciales() {

        // 1. RutaGastronomica
        listaServicios.add(new RutaGastronomica("Sabores de Frutillar y Kuchen Tradicional", 4.5, 4));
      
        // 2. PaseoLacustre
        listaServicios.add(new PaseoLacustre("Navegacion Lago Todos los Santos", 3.0, "Catamaran"));

        // 3. ExcursionCultural
        listaServicios.add(new ExcursionCultural("Circuito Colonizacion Alemana", 4.0, "Museo Colonial Aleman"));

        // 4. RutaGastronomica
        listaServicios.add(new RutaGastronomica("Ruta del Salmon y Curanto en Angelmo", 5.0, 3));
    
        // 5. PaseoLacustre
        listaServicios.add(new PaseoLacustre("Travesia Bahia de Puerto Varas", 1.5, "Lancha Techada"));

    }

    /**
     * Retorna la lista de servicios turísticos.
     */
    
    public List<ServicioTuristico> getListaServicios(){
    return listaServicios;
    }

    /**
     * Recorre la colección usando for-each y muestra la información aplicando polimorfismo.
     * Se invoca mostrarInformacion() desde la referencia ServicioTuristico sin usar instanceof.
     */

    public void mostrarTodosLosServicios() {

        System.out.println("========================================================================================================");
        System.out.println("                   LLANQUIHUE TOUR - CATALOGO DINAMICO DE SERVICIOS (SEMANA 7)                         ");
        System.out.println("========================================================================================================\n");

        for (ServicioTuristico servicio : listaServicios) {
            // Invocación polimórfica directa
            servicio.mostrarInformacion();
        }

        System.out.println("\n========================================================================================================");
    }
}
