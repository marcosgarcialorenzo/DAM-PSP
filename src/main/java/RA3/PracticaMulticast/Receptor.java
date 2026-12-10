package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class Receptor extends Thread {

    private final MulticastSocket socket;

    public Receptor(MulticastSocket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        // El array actua como memoria temporal para cada datagrama recibido.
        byte[] buf = new byte[1024];
        try {
            while (true) {
                DatagramPacket recibido = new DatagramPacket(buf, buf.length);
                // receive bloquea el hilo hasta que llega un datagrama por el puerto multicast.
                socket.receive(recibido);
                // getLength evita mostrar bytes vacios que hayan quedado en el array de 1024 posiciones.
                // La decodificacion UTF-8 permite interpretar correctamente texto en espanol.
                String mensaje = new String(recibido.getData(), 0, recibido.getLength(),
                        StandardCharsets.UTF_8);
                System.out.println(mensaje);
            }
        } catch (IOException e) {
            // Al cerrarse el socket desde el hilo principal, receive puede lanzar IOException.
            // En ese caso no se muestra un error: indica que el receptor ha terminado correctamente.
        }
    }
}