package org.example;
import java.util.List;
import java.util.Scanner;

public class Combate {
    public static boolean luchar(Personaje p, Monstruos m, Scanner sc) {
        int vidaEnemigo = m.getVida();
        boolean defenderse = false;
        m.mostrarDatos();
        System.out.println("Quieres combatir?");
        System.out.println("1. Enfrentar");
        System.out.println("2. Huir");
        if (Eventos.leerOpcion(sc, 1, 2) == 2) {
            return false;
        }
        while (vidaEnemigo > 0 && p.getVidaActual() > 0) {
            System.out.println("\nTu vida: " + p.getVidaActual() + "/" + p.getVidaMaxima());
            System.out.println("Mana: " + p.getManaActual() + "/" + p.getManaMaximo());
            System.out.println("Enemigo: " + vidaEnemigo + " PV");
            System.out.println("\n1. Ataque normal");
            System.out.println("2. Usar habilidad");
            System.out.println("3. Defenderse");

            int op = Eventos.leerOpcion(sc, 1, 4);
            if (op == 1) {
                int danio = Math.max(1, p.getAtaqueTotal() - m.getDefensa()
                );
                vidaEnemigo -= danio;
                System.out.println("Causaste " + danio + " de dano.");
            } else if (op == 2) {
                List<Habilidad> habilidades = p.getHabilidades();
                for (int i = 0; i < habilidades.size(); i++) {
                    Habilidad h = habilidades.get(i);
                    System.out.println((i + 1) + ". " + h.getNombre() + " (dano " + h.getDanio() + ", mana " + h.getCostoMana() + ")");
                }
                int opcion = Eventos.leerOpcion(sc, 1, habilidades.size()) - 1;
                Habilidad habilidad = habilidades.get(opcion);
                if (p.usarMana(habilidad.getCostoMana())) {
                    int danio = Math.max(1, habilidad.getDanio() - m.getDefensa());
                    vidaEnemigo -= danio;
                    System.out.println("Usaste " + habilidad.getNombre() + " e hiciste " + danio + " de dano.");
                } else {
                    System.out.println("No tienes suficiente mana.");
                }
            } else if (op == 3) {
                defenderse = true;
                System.out.println("Te preparas para defenderte.");
            }
            if (vidaEnemigo <= 0) {
                break;
            }
            int ataqueEnemigo = Math.random() < 0.25 ? m.getDanioHabilidad() : m.getAtaque();
            int defensaJugador = p.getDefensaTotal() + (defenderse ? 10 : 0);
            int recibido = Math.max(1, ataqueEnemigo - defensaJugador);
            p.recibirDanio(recibido);
            System.out.println("El monstruo te hizo " + recibido + " de dano.");
            defenderse = false;
        }
        if (p.getVidaActual() <= 0) {
            return false;
        }
        System.out.println("Derrotaste a " + m.getNombre());
        p.ganarExperiencia(m.getExperiencia());
        p.recuperarRecursos();
        return true;
    }
    public static boolean lucharJefeEspecial(
            Personaje p, JefesFinales j, Scanner sc) {
        j.mostrarDatos();
        System.out.println("Aparecio un JEFE");
        System.out.println("1. Enfrentar");
        System.out.println("2. Huir");
        if (Eventos.leerOpcion(sc, 1, 2) == 2) {
            System.out.println("Escapaste del jefe especial.");
            return true;
        }
        int vida = j.getVida();
        while (vida > 0 && p.getVidaActual() > 0) {
            System.out.println("\nTu vida: " + p.getVidaActual() + "/" + p.getVidaMaxima());
            System.out.println("Maná: " + p.getManaActual() + "/" + p.getManaMaximo());
            System.out.println("Jefe especial: " + vida + " PV");
            System.out.println("1. Ataque normal");
            System.out.println("2. Usar habilidad");
            System.out.println("3. Defenderse");
            int op = Eventos.leerOpcion(sc, 1, 4);
            boolean defensa = false;
            if (op == 1) {
                int danio = Math.max(1, p.getAtaqueTotal() - j.getDefensa());
                vida -= danio;
                System.out.println("Causaste " + danio + " de dano.");
            } else if (op == 2) {
                List<Habilidad> habilidades = p.getHabilidades();
                for (int i = 0; i < habilidades.size(); i++) {
                    Habilidad h = habilidades.get(i);
                    System.out.println((i + 1) + ". " + h.getNombre() + " (dano " + h.getDanio() + ", mana " + h.getCostoMana() + ")");
                }
                int opcion = Eventos.leerOpcion(sc, 1, habilidades.size()) - 1;
                Habilidad h = habilidades.get(opcion);
                if (p.usarMana(h.getCostoMana())) {
                    int danio = Math.max(1, h.getDanio() - j.getDefensa()
                    );
                    vida -= danio;
                    System.out.println("Usaste " +h.getNombre() + " e hiciste " + danio + " de dano.");
                } else {
                    System.out.println("No tienes suficiente mana.");
                }
            } else if (op == 3) {
                defensa = true;
                System.out.println("Te preparas para defenderte.");
            }
            if (vida <= 0) {
                break;
            }
            int ataqueEnemigo = Math.random() < 0.3? j.getDanioHabilidad() : j.getAtaque();
            int recibido = Math.max(1, ataqueEnemigo -p.getDefensaTotal() -(defensa ? 10 : 0));
            p.recibirDanio(recibido);
            System.out.println(j.getNombre() + " te hizo " + recibido + " de dano.");
        }
        if (p.getVidaActual() <= 0) {
            return false;
        }
        System.out.println("Derrotaste al jefe especial " + j.getNombre());
        p.ganarExperiencia(j.getExperiencia());
        p.recuperarRecursos();
        return true;
    }
    public static boolean lucharJefe(
            Personaje p, JefesFinales j, Scanner sc) {
        int vida = j.getVida();
        j.mostrarDatos();
        System.out.println("Es obligatorio enfrentar al jefe");
        while (vida > 0 && p.getVidaActual() > 0) {
            System.out.println("\nTu vida: " + p.getVidaActual());
            System.out.println("Mana: " + p.getManaActual());
            System.out.println("Jefe: " + vida + " PV");
            System.out.println("1. Ataque");
            System.out.println("2. Habilidad");
            System.out.println("3. Defenderse");
            int op = Eventos.leerOpcion(sc, 1, 3);
            boolean defensa = false;
            if (op == 1) {
                vida -= Math.max(1, p.getAtaqueTotal() - j.getDefensa());
            } else if (op == 2) {
                List<Habilidad> habilidades = p.getHabilidades();
                for (int i = 0; i < habilidades.size(); i++) {
                    System.out.println((i + 1) + ". " + habilidades.get(i).getNombre());
                }
                int opcion = Eventos.leerOpcion(sc, 1, habilidades.size()) - 1;
                Habilidad h = habilidades.get(opcion);
                if (p.usarMana(h.getCostoMana())) {
                    vida -= Math.max(1, h.getDanio() - j.getDefensa());
                } else {
                    System.out.println("No tienes suficiente mana.");
                }
            } else {
                defensa = true;
            }
            if (vida <= 0) {
                break;
            }
            int ataqueEnemigo = Math.random() < 0.3 ? j.getDanioHabilidad() : j.getAtaque();
            int recibido = Math.max(1, ataqueEnemigo - p.getDefensaTotal() - (defensa ? 10 : 0));
            p.recibirDanio(recibido);
            System.out.println(j.getNombre() + " te hizo " + recibido + " de dano.");
        }
        if (p.getVidaActual() <= 0) {
            return false;
        }
        System.out.println("Derrotaste al jefe " + j.getNombre());
        p.ganarExperiencia(j.getExperiencia());
        p.recuperarRecursos();
        return true;
    }
}