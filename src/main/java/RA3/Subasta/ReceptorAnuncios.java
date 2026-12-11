package RA3.Subasta;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class ReceptorAnuncios extends Thread {
    private final MulticastSocket socket;

    public ReceptorAnuncios(MulticastSocket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        byte[] buf = new byte[1024];
        try {
            while (true) {
                DatagramPacket paquete = new DatagramPacket(buf, buf.length);
                socket.receive(paquete);   // BLOQUEA hasta que llega un anuncio
                // Solo los bytes recibidos (getLength) y en UTF-8
                System.out.println("*** " + new String(paquete.getData(), 0, paquete.getLength(),
                        StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            // Socket cerrado al salir el cliente: el hilo termina sin más
        }
    }
}