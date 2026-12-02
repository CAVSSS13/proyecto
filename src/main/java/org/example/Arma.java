package org.example;

public class Arma {
    private final String nombre;
    private final int bonificacionAtaque;
    public Arma(String nombre, int bonificacionAtaque) {
        this.nombre = nombre;
        this.bonificacionAtaque = bonificacionAtaque;
    }
    public String getNombre() {
        return nombre;
    }
    public int getBonificacionAtaque() {
        return bonificacionAtaque;
    }
}