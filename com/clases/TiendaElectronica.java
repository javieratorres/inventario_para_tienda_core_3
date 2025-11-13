package com.clases;
import java.util.ArrayList;

public class TiendaElectronica {
    //Atributos
    private ArrayList<ProductoElectrodomesticos> listaDeProductos;
    
    // Constructor
    public TiendaElectronica() {
        listaDeProductos = new ArrayList<>();
    }

    //METODOS 
    //Implementa métodos para agregar un producto al inventario, mostrar todos los productos disponibles y buscar un producto por su nombre
    public void agregarProducto(ProductoElectrodomesticos producto) {
        listaDeProductos.add(producto);
    }
    
    public void mostrarProductos() {
        for (ProductoElectrodomesticos producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }


    public ProductoElectrodomesticos buscarProducto(String nombre) {
        for (ProductoElectrodomesticos producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }


    //Implementa un método para realizar una venta, que reduce la cantidad disponible del producto vendido. Si la cantidadDisponible del producto ha llegado a cero no reducir la cantidad pero mostrar un mensaje con “Producto agotado”
    public void realizarVenta(String nombre) {
        ProductoElectrodomesticos producto = buscarProducto(nombre);
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                System.out.println("Venta realizada. Quedan " + producto.getCantidadDisponible() + " unidades de " + nombre);
            } else {
                System.out.println("Producto agotado: " + nombre);
            }
        } else {
            System.out.println("El producto no existe en el inventario.");
        }
    }
}

