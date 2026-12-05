/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Mapache
 */
public class RutaGastronomica extends ServicioTuristico{
    private int numeroParadas;

    public RutaGastronomica(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    public RutaGastronomica(String nombre, double duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        this.numeroParadas = numeroParadas;
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tipo: Ruta Gastronomica | Paradas de degustacion : " + numeroParadas);
    }

   
}
