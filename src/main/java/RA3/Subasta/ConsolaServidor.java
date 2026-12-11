package RA3.Subasta;

import java.util.Scanner;

public class ConsolaServidor extends Thread {
    private final Subasta subasta;
    private final Anunciador anunciador;

    public ConsolaServidor(Subasta subasta, Anunciador anunciador) {
        this.subasta = subasta;
        this.anunciador = anunciador;
    }

    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            if (sc.nextLine().trim().equalsIgnoreCase("cerrar")) {
                // cerrar() es true solo si la cerramos nosotros (no el temporizador)
                if (subasta.cerrar()) {
                    anunciador.anunciar("SUBASTA CERRADA. Ganador: "
                            + subasta.getMejorPostor() + " con " + subasta.getMejorPuja());
                }
                break;
            }
        }
    }
}