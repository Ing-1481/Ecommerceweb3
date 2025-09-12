package com.ecommerce;

public abstract class GestorInventario {
    public abstract void anadirProducto(String nombre, int cantidad);
    public abstract void eliminarProducto(String nombre);
    public abstract void actualizarStock(String nombre, int nuevaCantidad);
}

