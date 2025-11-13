package com.clases;

public class Televisor extends ProductoElectrodomesticos {
    private double tamañoPantalla;
    private String resolucion;

    // Constructor
    public Televisor(String nombre, double precio, int cantidadDisponible, double tamañoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamañoPantalla = tamañoPantalla;
        this.resolucion = resolucion;
    }

    // Sobrescribir el método mostrarInformacion()
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tamaño de pantalla: " + tamañoPantalla + " pulgadas");
        System.out.println("Resolución: " + resolucion);
    }
}
