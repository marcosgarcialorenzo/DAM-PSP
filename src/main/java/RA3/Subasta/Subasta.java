package RA3.Subasta;

public class Subasta {
    private int mejorPuja = 0;
    private String mejorPostor = "nadie";
    private boolean abierta = true;
    private int numPujas = 0;   // para detectar actividad (bonus de 30 s)

    // Comprobar Y actualizar en UN solo método synchronized: así es atómico
    public synchronized boolean pujar(String nombre, int cantidad) {
        if (!abierta || cantidad <= mejorPuja) {
            return false;
        }
        mejorPuja = cantidad;
        mejorPostor = nombre;
        numPujas++;
        notifyAll();            // despierta al temporizador
        return true;
    }

    // Devuelve true solo a quien consigue cerrarla (así solo uno anuncia el ganador)
    public synchronized boolean cerrar() {
        if (!abierta) return false;
        abierta = false;
        notifyAll();
        return true;
    }

    // BONUS: espera 'ms' sin pujas. Devuelve true si ELLA cierra la subasta por inactividad.
    public synchronized boolean esperarInactividad(long ms) throws InterruptedException {
        long limite = System.currentTimeMillis() + ms;
        int pujasVistas = numPujas;
        while (abierta) {
            long resto = limite - System.currentTimeMillis();
            if (resto <= 0) {            // pasó el tiempo sin pujas
                abierta = false;
                return true;
            }
            wait(resto);                 // libera el monitor mientras espera
            if (numPujas != pujasVistas) {   // hubo puja: reiniciamos el plazo
                pujasVistas = numPujas;
                limite = System.currentTimeMillis() + ms;
            }
        }
        return false;                    // la cerró otro (consola)
    }

    public synchronized int getMejorPuja()      { return mejorPuja; }
    public synchronized String getMejorPostor() { return mejorPostor; }
    public synchronized boolean isAbierta()     { return abierta; }
}