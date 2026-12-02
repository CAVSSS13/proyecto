package org.example;
import java.util.ArrayList;
import java.util.List;

public class Monstruos {
    private final String nombre;
    private final int nivel, vida, ataque, defensa, experiencia;
    private final String habilidad;
    private final int danioHabilidad;
    public Monstruos(String nombre, int nivel, int vida, int ataque, int defensa, int experiencia, String habilidad, int danioHabilidad) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.experiencia = experiencia;
        this.habilidad = habilidad;
        this.danioHabilidad = danioHabilidad;
    }
    public static List<Monstruos> catalogo() {
        List<Monstruos> lista = new ArrayList<>();
        lista.add(new Monstruos("Leñador",1,35,15,2,35,"Salpicadura",9));
        lista.add(new Monstruos("Lobo",1,45,13,3,40,"Mordida",12));
        lista.add(new Monstruos("Goblin",1,42,10,3,45,"Punalada",13));
        lista.add(new Monstruos("Murcielago",1,30,11,1,35,"Picado",10));
        lista.add(new Monstruos("Arana",1,38,12,2,45,"Veneno",11));
        lista.add(new Monstruos("Esqueleto",2,55,18,5,55,"Corte oseo",15));
        lista.add(new Monstruos("PEKKA",2,75,25,5,65,"Golpe pesado",18));
        lista.add(new Monstruos("BERSERKER",2,58,17,3,60,"Desgarro",17));
        lista.add(new Monstruos("Bandida",2,62,20,4,60,"Ataque furtivo",16));
        lista.add(new Monstruos("ESBIRROS",2,48,20,2,55,"Aguijon",19));
        lista.add(new Monstruos("MEGA CABALLERO",3,100,22,8,85,"Aplastamiento",22));
        lista.add(new Monstruos("Mago electrico",3,70,25,4,90,"Rayo oscuro",25));
        lista.add(new Monstruos("Golem",3,115,16,28,95,"Puno rocoso",22));
        lista.add(new Monstruos("MEGA ESBIRRO",3,78,25,5,90,"Zarpazo",26));
        lista.add(new Monstruos("Caballero",3,95,27,9,100,"Tajo maldito",24));
        lista.add(new Monstruos("BEBE DRAGON",4,115,30,8,125,"Llama infernal",30));
        lista.add(new Monstruos("GIGANTE DUENDE",4,150,32,12,130,"Mazazo",31));
        lista.add(new Monstruos("SAPO",4,130,26,20,140,"Aliento toxico",33));
        lista.add(new Monstruos("REY ESQUELETO",4,100,27,6,125,"Drenaje",32));
        lista.add(new Monstruos("DRAGON INFERNAL",5,190,30,14,180,"Aliento igneo",38));
        return lista;
    }
    public static Monstruos aleatorio(List<Monstruos> catalogo, int nivelJugador) {
        List<Monstruos> posibles = new ArrayList<>();
        for (Monstruos m : catalogo) {
            if (m.nivel <= nivelJugador + 1) {
                posibles.add(m);
            }
        }
        if (posibles.isEmpty()) {
            posibles.addAll(catalogo);
        }
        return posibles.get((int) (Math.random() * posibles.size()));
    }
    public void mostrarDatos() {
        System.out.println("\nMONSTRUO: " + nombre + " | Nivel " + nivel);
        System.out.println("Vida: " + vida + " | Ataque: " + ataque + " | Defensa: " + defensa);
        System.out.println("Habilidad: " + habilidad + " (dano " + danioHabilidad + ")");
    }
    public String getNombre() { return nombre; }
    public int getNivel() { return nivel; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public int getExperiencia() { return experiencia; }
    public String getHabilidad() { return habilidad; }
    public int getDanioHabilidad() { return danioHabilidad; }
}