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
        byte[] buf = new byte[1024];
        try {
            while (true) {
                DatagramPacket recibido = new DatagramPacket(buf, buf.length);
                socket.receive(recibido);   // BLOQUEA hasta que llega algo al grupo
                // Solo los bytes recibidos (getLength), en UTF-8
                String mensaje = new String(recibido.getData(), 0, recibido.getLength(),
                        StandardCharsets.UTF_8);
                System.out.println(mensaje);
            }
        } catch (IOException e) {
            // Socket cerrado al salir el usuario: el hilo termina sin más
        }
    }
}