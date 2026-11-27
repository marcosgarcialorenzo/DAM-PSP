package RA3.Practica3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Chat {
    public static final String FIN = "<<FIN>>";
    private final List<Queue<String>> buzones = new ArrayList<>();

    public synchronized Queue<String> unirse() {
        Queue<String> buzon = new LinkedList<>();
        buzones.add(buzon);
        return buzon;
    }

    public synchronized void salir(Queue<String> buzon) {
        buzones.removeIf(b -> b == buzon); // comparar por referencia, no por contenido
        buzon.add(FIN);                    // despierta al consumidor para que termine
        notifyAll();
    }

    // PRODUCTOR: copia el mensaje en los buzones de todos menos el emisor
    public synchronized void producir(String msg, Queue<String> emisor) {
        for (Queue<String> b : buzones) {
            if (b != emisor) {
                b.add(msg);
            }
        }
        notifyAll();
    }

    // CONSUMIDOR: espera a tener algo en SU buzón
    public synchronized String consumir(Queue<String> buzon) throws InterruptedException {
        while (buzon.isEmpty()) {
            wait();
        }
        return buzon.poll();
    }
}