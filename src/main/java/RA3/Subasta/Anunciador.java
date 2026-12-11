package RA3.Subasta;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class Anunciador {
    static final int PUERTO_GRUPO = 12346;

    private final MulticastSocket socket;
    private final InetAddress grupo;

    public Anunciador(MulticastSocket socket, InetAddress grupo) {
        this.socket = socket;
        this.grupo = grupo;
    }

    // synchronized: varios hilos (workers, consola, temporizador) comparten este socket
    public synchronized void anunciar(String texto) {
        // Bytes en UTF-8 y su longitud real (NO texto.length(): rompe tildes y ñ)
        byte[] datos = texto.getBytes(StandardCharsets.UTF_8);
        DatagramPacket paquete = new DatagramPacket(datos, datos.length, grupo, PUERTO_GRUPO);
        try {
            socket.send(paquete);
        } catch (IOException e) {
            System.out.println("Error al anunciar: " + e.getMessage());
        }
    }
}