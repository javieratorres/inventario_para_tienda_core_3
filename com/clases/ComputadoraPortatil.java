package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomesticos{
    private String marca;
    private String memoriaRAM;
    private int numeroSerie;


    //Constructor 
    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, String memoriaRAM, int numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

        // Sobrescribir el método mostrarInformacion()
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Marca: " + marca);
        System.out.println("Memoria RAM: " + memoriaRAM);
        System.out.println("Número de serie: " + numeroSerie);
    }
}
