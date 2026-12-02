package org.example;
import java.util.Scanner;

public class Cofre {
    public static void abrir(Personaje p, Scanner sc) {
        System.out.println("\nEncontraste un cofre");
        System.out.println("1. Abrir cofre");
        System.out.println("2. Ignorarlo");
        int op = Eventos.leerOpcion(sc, 1, 2);
        if (op == 2) {
            System.out.println("Dejas el cofre atras.");
            return;
        }
        Object objeto = Loot.recompensaAleatoria();
        if (objeto instanceof Arma) {
            Arma nueva = (Arma)objeto;
            System.out.println("\nEncontraste: " + nueva.getNombre());
            System.out.println("Bonificacion de ataque: +" + nueva.getBonificacionAtaque());
            System.out.println("Arma actual: " + p.getArma().getNombre());
            System.out.println("1. Equipar");
            System.out.println("2. Conservar arma actual");
            if (Eventos.leerOpcion(sc, 1, 2) == 1) {p.equiparArma(nueva);
                System.out.println("Arma equipada.");
            }
        } else {
            Armadura nueva = (Armadura)objeto;
            System.out.println("\nEncontraste: " + nueva.getNombre());
            System.out.println("Bonificacion de defensa: +" + nueva.getBonificacionDefensa());
            System.out.println("Armadura actual: " + (p.getArmadura() == null ? "Ninguna" : p.getArmadura().getNombre()));
            System.out.println("1. Equipar");
            System.out.println("2. Conservar armadura actual");
            if (Eventos.leerOpcion(sc, 1, 2) == 1) {
                p.equiparArmadura(nueva);
                System.out.println("Armadura equipada.");
            }
        }
    }
}