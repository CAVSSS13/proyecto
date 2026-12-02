package org.example;

public class Armadura {
    private final String nombre;
    private final int bonificacionDefensa;
    public Armadura(String nombre, int bonificacionDefensa) {
        this.nombre = nombre;
        this.bonificacionDefensa = bonificacionDefensa;
    }
    public String getNombre() {
        return nombre;
    }
    public int getBonificacionDefensa() {
        return bonificacionDefensa;
    }
}