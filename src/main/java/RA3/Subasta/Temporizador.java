package RA3.Subasta;

public class Temporizador extends Thread {
    private final Subasta subasta;
    private final Anunciador anunciador;

    public Temporizador(Subasta subasta, Anunciador anunciador) {
        this.subasta = subasta;
        this.anunciador = anunciador;
        setDaemon(true);   // no impide que el programa termine
    }

    @Override
    public void run() {
        try {
            if (subasta.esperarInactividad(30_000)) {   // true => la cerró por inactividad
                anunciador.anunciar("SUBASTA CERRADA. Ganador: "
                        + subasta.getMejorPostor() + " con " + subasta.getMejorPuja());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}