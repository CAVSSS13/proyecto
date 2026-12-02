package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("================================");
        System.out.println("       GTA VI");
        System.out.println("================================");
        Personaje jugador = new Personaje();
        List<Habilidad> catalogo = new ArrayList<>();
        catalogo.add(new Habilidad(
                "Bola de fuego", "Una bola con fuego", 25, 12));

        catalogo.add(new Habilidad(
                "Terremoto", "Un terremoto terrestre", 22, 10));

        catalogo.add(new Habilidad(
                "Flechas", "Rafaga de flechas", 28, 14));

        catalogo.add(new Habilidad(
                "Hielo", "Congela", 24, 11));

        catalogo.add(new Habilidad(
                "Rayo", "Una descarga eléctrica", 32, 18));

        Collections.shuffle(catalogo);
        jugador.agregarHabilidad(catalogo.get(0));
        jugador.agregarHabilidad(catalogo.get(1));
        jugador.mostrarEstadisticas();
        List<Biomas> opciones = Eventos.elegirBiomas();
        System.out.println("\nLos biomas disponibles son:");
        for (int i = 0; i < opciones.size(); i++) {
            System.out.println((i + 1) + ". " + opciones.get(i).getNombre());
        }
        System.out.print("\nElige un bioma: ");
        int elegido = Eventos.leerOpcion(sc, 1, 2) - 1;
        List<Biomas> orden = new ArrayList<>();
        orden.add(opciones.get(elegido));
        for (Biomas b : Biomas.catalogo()) {
            if (!b.getNombre().equals(opciones.get(elegido).getNombre())) {
                orden.add(b);
            }
        }
        for (int i = 0; i < orden.size(); i++) {
            if (jugador.getVidaActual() <= 0) {
                break;
            }
            if (i > 0) {
                System.out.println("\nBiomas restantes:");
                for (int j = i; j < orden.size(); j++) {
                    System.out.println((j - i + 1) + ". " + orden.get(j).getNombre());
                }
                System.out.print("Elige el siguiente bioma: ");
                int siguiente = Eventos.leerOpcion(sc, 1, orden.size() - i) - 1 + i;
                Biomas temporal = orden.get(i);
                orden.set(i, orden.get(siguiente));
                orden.set(siguiente, temporal);
            }
            Eventos.explorarBioma(jugador, orden.get(i), sc
            );
        }
        if (jugador.getVidaActual() <= 0) {
            System.out.println("\nHas muerto La partida termina");
        } else {
            System.out.println("\nHas terminado el GTA VI GGS");
        }
        jugador.mostrarEstadisticas();
        sc.close();

    }
}