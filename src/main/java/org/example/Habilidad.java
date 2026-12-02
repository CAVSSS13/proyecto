package org.example;

public class Habilidad {
    private final String nombre;
    private final String descipcion;
    private final int danio;
    private final int costoMana;
    public Habilidad(String nombre, String descipcion, int danio, int costoMana){
        this.nombre = nombre;
        this.descipcion = descipcion;
        this.danio = danio;
        this.costoMana = costoMana;
    }
    public String getNombre(){return nombre;}
    public String getDescipcion(){return descipcion;}
    public int getDanio(){return danio;}
    public int getCostoMana(){return costoMana;}
}
