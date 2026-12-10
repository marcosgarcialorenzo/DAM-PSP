package RA3.Practica3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Chat {
    // Mensaje interno que indica que un cliente se ha desconectado.
    // No se envia a los clientes; sirve para despertar y terminar el hilo consumidor.
    public static final String FIN = "<<FIN>>";
    // Cada cliente tiene su propia cola. El servidor usa esta lista para saber
    // a quien debe copiar cada mensaje recibido.
    private final List<Queue<String>> buzones = new ArrayList<>();

    // Crea una cola nueva para un cliente y la registra en el chat.
    // synchronized impide que varias conexiones modifiquen la lista al mismo tiempo.
    public synchronized Queue<String> unirse() {
        Queue<String> buzon = new LinkedList<>();
        buzones.add(buzon);
        return buzon;
    }

    // Elimina la cola del cliente que sale y anade FIN para liberar su hilo consumidor.
    // notifyAll despierta a los hilos bloqueados en wait().
    public synchronized void salir(Queue<String> buzon) {
        buzones.removeIf(b -> b == buzon); // Compara objetos por referencia para eliminar el buzon correcto.
        buzon.add(FIN);
        notifyAll();
    }

    // PRODUCTOR: coloca una copia del mensaje en cada buzon excepto en el del emisor.
    // De este modo un usuario no recibe como mensaje propio el texto que acaba de escribir.
    public synchronized void producir(String msg, Queue<String> emisor) {
        for (Queue<String> b : buzones) {
            if (b != emisor) {
                b.add(msg);
            }
        }
        // Informa a los consumidores que ya tienen una nueva entrada disponible.
        notifyAll();
    }

    // CONSUMIDOR: espera dentro de su buzon hasta que haya un mensaje.
    // wait() libera temporalmente el bloqueo synchronized y ahorra trabajo ocupado en bucle.
    // InterruptedException permite cerrar correctamente el hilo si se interrumpe.
    public synchronized String consumir(Queue<String> buzon) throws InterruptedException {
        while (buzon.isEmpty()) {
            wait();
        }
        return buzon.poll();
    }
}