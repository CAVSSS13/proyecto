package org.example;
import java.util.ArrayList;
import java.util.List;

public class Personaje {
    private int nivel = 1;
    private int experiencia = 0;
    private int vidaMaxima = 100;
    private int vidaActual = 100;
    private int manaMaximo = 50;
    private int manaActual = 50;
    private int ataque = 15;
    private int defensa = 5;
    private Arma arma = new Arma("Espada de madera", 2);
    private Armadura armadura = null;
    private final List<Habilidad> habilidades = new ArrayList<>();
    public int experienciaNecesaria() {
        if (nivel >= 5) return 0;
        return (int) Math.ceil(100 * Math.pow(1.5, nivel - 1));
    }
    public void ganarExperiencia(int cantidad) {
        if (cantidad <= 0 || nivel >= 5) return;
        experiencia += cantidad;
        System.out.println("Obtienes " + cantidad + " EXP.");
        while (nivel < 5 && experiencia >= experienciaNecesaria()) {
            experiencia -= experienciaNecesaria();
            subirNivel();
        }
        if (nivel == 5) experiencia = 0;
    }
    private void subirNivel() {
        nivel++;
        vidaMaxima = aumentar(vidaMaxima);
        manaMaximo = aumentar(manaMaximo);
        ataque = aumentar(ataque);
        defensa = aumentar(defensa);
        vidaActual = vidaMaxima;
        manaActual = manaMaximo;
        System.out.println("\n¡Subiste al nivel " + nivel + "!");
    }
    private int aumentar(int valor) {
        return (int) Math.ceil(valor * 1.15);
    }
    public boolean agregarHabilidad(Habilidad habilidad) {
        if (habilidades.size() >= 2) return false;
        habilidades.add(habilidad);
        return true;
    }
    public void recibirDanio(int cantidad) {
        int danio = Math.max(0, cantidad);
        vidaActual = Math.max(0, vidaActual - danio);
    }
    public boolean usarMana(int cantidad) {
        if (cantidad < 0 || cantidad > manaActual) return false;
        manaActual -= cantidad;
        return true;
    }
    public void recuperarRecursos() {
        vidaActual = vidaMaxima;
        manaActual = manaMaximo;
    }
    public void equiparArma(Arma nueva) {
        arma = nueva;
    }
    public void equiparArmadura(Armadura nueva) {
        armadura = nueva;
    }
    public int getAtaqueTotal() {
        return ataque + (arma == null ? 0 : arma.getBonificacionAtaque());
    }
    public int getDefensaTotal() {
        return defensa + (armadura == null ? 0 : armadura.getBonificacionDefensa());
    }
    public void mostrarEstadisticas() {
        System.out.println("\n===== PERSONAJE =====");
        System.out.println("Nivel: " + nivel + (nivel == 5 ? " (MAX)" : ""));
        System.out.println("EXP: " + experiencia + "/" + (nivel == 5 ? "MAX" : experienciaNecesaria()));
        System.out.println("Vida: " + vidaActual + "/" + vidaMaxima);
        System.out.println("Mana: " + manaActual + "/" + manaMaximo);
        System.out.println("Ataque base: " + ataque + " | Total: " + getAtaqueTotal());
        System.out.println("Defensa base: " + defensa + " | Total: " + getDefensaTotal());
        System.out.println("Arma: " + arma.getNombre());
        System.out.println("Armadura: " +
                (armadura == null ? "Ninguna" : armadura.getNombre()));
        System.out.println("\nHabilidades:");
        for (Habilidad h : habilidades) {
            System.out.println("- " + h.getNombre() + " (Dano " + h.getDanio() + ", mana " + h.getCostoMana() + ")");
        }
    }
    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }
    public int getVidaActual() { return vidaActual; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getManaActual() { return manaActual; }
    public int getManaMaximo() { return manaMaximo; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public Arma getArma() { return arma; }
    public Armadura getArmadura() { return armadura; }
    public List<Habilidad> getHabilidades() {
        return habilidades;
    }
}