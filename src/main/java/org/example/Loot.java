package org.example;
import java.util.ArrayList;
import java.util.List;

public class Loot {
    public static List<Arma> armas() {
        List<Arma> lista = new ArrayList<>();
        lista.add(new Arma("Espada de hierro", 5));
        lista.add(new Arma("Hacha de diamante", 8));
        lista.add(new Arma("Sable de luz", 7));
        lista.add(new Arma("Martillo de Thor", 10));
        lista.add(new Arma("Ekxalibur", 13));
        return lista;
    }
    public static List<Armadura> armaduras() {
        List<Armadura> lista = new ArrayList<>();
        lista.add(new Armadura("cota de malla", 3));
        lista.add(new Armadura("Armadura de cuero", 5));
        lista.add(new Armadura("Armadura de hierro", 8));
        lista.add(new Armadura("Armadura de diamante", 11));
        lista.add(new Armadura("Armadura de netherite", 15));
        return lista;
    }
    public static Object recompensaAleatoria() {
        boolean esArma = Math.random() < 0.5;
        if (esArma) {
            List<Arma> lista = armas();
            return lista.get((int)(Math.random() * lista.size())
            );
        }
        List<Armadura> lista = armaduras();
        return lista.get(
                (int)(Math.random() * lista.size())
        );
    }
}