package org.example;

public class Biomas {
    private final String nombre;
    private final int pesoMonstruo;
    private final int pesoCofre;
    private final int pesoEvento;
    public Biomas(String nombre, int pesoMonstruo, int pesoCofre, int pesoEvento) {
        this.nombre = nombre;
        this.pesoMonstruo = pesoMonstruo;
        this.pesoCofre = pesoCofre;
        this.pesoEvento = pesoEvento;
    }
    public String getNombre() {
        return nombre;
    }
    public int getPesoMonstruo() {
        return pesoMonstruo;
    }
    public int getPesoCofre() {
        return pesoCofre;
    }
    public int getPesoEvento() {
        return pesoEvento;
    }
    public static Biomas[] catalogo() {
        return new Biomas[] {
                new Biomas("Aldea perdida entre las hojas", 55, 25, 20),
                new Biomas("Nether", 65, 15, 20),
                new Biomas("Castillo de frozen", 45, 30, 25)
        };
    }
}