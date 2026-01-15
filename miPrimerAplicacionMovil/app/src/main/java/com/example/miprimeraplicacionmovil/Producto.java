package com.example.miprimeraplicacionmovil;

import java.io.Serializable;

public class Producto implements Serializable {
    String nombre;
    double precio;
    String descripcion;
    int imagenResId;

    public Producto(String nombre, double precio, String descripcion, int imagenResId) {
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.imagenResId = imagenResId;
    }
}
