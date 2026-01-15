package com.example.miprimeraplicacionmovil;
import java.io.Serializable;
import java.util.List;

public class Restaurante implements Serializable {
    String nombre;
    List<Producto> comidas;
    List<Producto> bebidas;
    List<Producto> complementos;

    public Restaurante(String nombre, List<Producto> comidas, List<Producto> bebidas, List<Producto> complementos) {
        this.nombre = nombre;
        this.comidas = comidas;
        this.bebidas = bebidas;
        this.complementos = complementos;
    }
    public List<Producto> getComplementos() {
        return complementos;
    }

    public List<Producto> getBebidas() {
        return bebidas;
    }

    public List<Producto> getComidas() {
        return comidas;
    }

    public String getNombre() {
        return nombre;
    }
}
