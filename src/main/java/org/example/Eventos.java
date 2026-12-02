package org.example;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Eventos {
    public static int leerOpcion(Scanner sc, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(sc.nextLine());
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Opción inválida. Intenta de nuevo: ");
        }
    }
    public static List<Biomas> elegirBiomas() {
        List<Biomas> lista = new ArrayList<>();
        Collections.addAll(lista, Biomas.catalogo());
        Collections.shuffle(lista);
        return lista.subList(0, 2);
    }
    public static void explorarBioma(
            Personaje p, Biomas bioma, Scanner sc) {
        System.out.println("\n===== EXPLORANDO: " + bioma.getNombre() + " =====");
        for (int evento = 1; evento <= 6; evento++) {
            System.out.println("\n--- Evento " + evento + " de 6 ---");
            if (evento == 6) {
                JefesFinales jefe = JefesFinales.porBioma(bioma.getNombre());
                if (!Combate.lucharJefe(p, jefe, sc)) {
                    return;
                }
                continue;
            }
            int total = bioma.getPesoMonstruo() + bioma.getPesoCofre() + bioma.getPesoEvento();
            int r = (int)(Math.random() * total);
            if (r < bioma.getPesoMonstruo()) {
                int encuentro = (int)(Math.random() * 22);
                if (encuentro < 20) {
                    Monstruos monstruo = Monstruos.aleatorio(Monstruos.catalogo(), p.getNivel());
                    boolean vivo = Combate.luchar(p, monstruo, sc);
                    if (!vivo && p.getVidaActual() <= 0) {
                        return;
                    }
                } else {
                    JefesFinales jefeEspecial = JefesFinales.aleatorioEspecial();
                    boolean vivo = Combate.lucharJefeEspecial(p, jefeEspecial, sc);
                    if (!vivo && p.getVidaActual() <= 0) {
                        return;
                    }
                }
            } else if (r < bioma.getPesoMonstruo() + bioma.getPesoCofre()) {
                Cofre.abrir(p, sc);
            }
            if (p.getVidaActual() <= 0) {
                return;
            }
        }
    }
}