package RA3.Practica4;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class Receptor extends Thread {
private final MulticastSocket socket;

    Receptor(MulticastSocket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        byte[] buf = new byte[1024];
        try {
            while (true) {
                DatagramPacket recibido = new DatagramPacket(buf, buf.length);
                socket.receive(recibido);
                String mensaje = new String(recibido.getData(), 0, recibido.getLength(), StandardCharsets.UTF_8);
                System.out.println(mensaje);
                // TODO 2: crea el DatagramPacket sobre buf, haz socket.receive(...) y muestra
                //         el mensaje usando solo los bytes recibidos (getLength), en UTF-8
            }
        } catch (IOException e) {
            // Socket cerrado: el usuario ha escrito "salir". Terminamos el hilo sin más.
        }
    }
}
