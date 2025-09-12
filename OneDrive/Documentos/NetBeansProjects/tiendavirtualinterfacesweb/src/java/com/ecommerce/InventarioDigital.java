package com.ecommerce;

import java.util.HashMap;
import java.util.Map;

public class InventarioDigital extends GestorInventario {
    private final Map<String, Integer> inventario = new HashMap<>();

    @Override
    public void anadirProducto(String nombre, int cantidad) {
        inventario.put(nombre, cantidad);
        System.out.println("Producto digital añadido: " + nombre + " | Licencias: " + cantidad);
    }

    @Override
    public void eliminarProducto(String nombre) {
        inventario.remove(nombre);
        System.out.println("Producto digital eliminado: " + nombre);
    }

    @Override
    public void actualizarStock(String nombre, int nuevaCantidad) {
        if (inventario.containsKey(nombre)) {
            inventario.put(nombre, nuevaCantidad);
            System.out.println("Stock digital actualizado: " + nombre + " → " + nuevaCantidad);
        } else {
            System.out.println("El producto no existe en inventario digital.");
        }
    }
}
