package org.example;
import java.util.ArrayList;
import java.util.List;

public class JefesFinales {
    private final String nombre, bioma, habilidad;
    private final int vida, ataque, defensa, experiencia, danioHabilidad;
    public JefesFinales(String nombre, String bioma, int vida, int ataque, int defensa, int experiencia, String habilidad, int danioHabilidad) {
        this.nombre = nombre;
        this.bioma = bioma;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.experiencia = experiencia;
        this.habilidad = habilidad;
        this.danioHabilidad = danioHabilidad;
    }
    public static List<JefesFinales> catalogo() {
        List<JefesFinales> lista = new ArrayList<>();
        lista.add(new JefesFinales("Rey barbaro", "Aldea perdida entre las hojas", 150, 32, 18, 300, "Flor ancestral ", 42));
        lista.add(new JefesFinales("Reina arquera", "Nether", 150, 38, 16, 350, "Lluvia de fuego", 48));
        lista.add(new JefesFinales("Mago de hielo", "Castillo de frozen", 150, 35, 20, 350, "Tormenta glacial", 45));
        lista.add(new JefesFinales("Chispitas", "Especial", 150, 43, 20, 450, "Ruptura", 55));
        lista.add(new JefesFinales("Dragon ", "Especial", 150, 48, 24, 550, "Aliento ancestral", 62));
        return lista;
    }
    public static JefesFinales aleatorioEspecial() {
        List<JefesFinales> especiales = new ArrayList<>();
        for (JefesFinales j : catalogo()) {
            if (j.bioma.equals("Especial")) {
                especiales.add(j);
            }
        }
        return especiales.get(
                (int)(Math.random() * especiales.size())
        );
    }
    public static JefesFinales porBioma(String bioma) {
        for (JefesFinales j : catalogo()) {
            if (j.bioma.equals(bioma)) {
                return j;
            }
        }
        return null;
    }
    public void mostrarDatos() {
        System.out.println("\n===== JEFE FINAL: " + nombre + " =====");
        System.out.println("Vida: " + vida + " | Ataque: " + ataque + " | Defensa: " + defensa);
        System.out.println("Habilidad: " + habilidad + " (dano " + danioHabilidad + ")");
    }
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public int getExperiencia() { return experiencia; }
    public String getHabilidad() { return habilidad; }
    public int getDanioHabilidad() { return danioHabilidad; }
}