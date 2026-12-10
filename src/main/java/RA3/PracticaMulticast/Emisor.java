package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Emisor extends Thread {

    static final int PUERTO_SERVIDOR = 5000;

    private final DatagramSocket envio;
    private final String nick;
    private final InetAddress servidor;   // InetAddress, no String
    private final Scanner sc;             // el mismo Scanner que usó el main

    public Emisor(DatagramSocket envio, String nick, InetAddress servidor, Scanner sc) {
        this.envio = envio;
        this.nick = nick;
        this.servidor = servidor;
        this.sc = sc;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String linea = sc.nextLine();                       // BLOQUEA hasta que el usuario escribe
                if (linea.equalsIgnoreCase("salir")) break;         // sale SOLO este usuario

                String mensaje = nick + ": " + linea;
                byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
                DatagramPacket paquete =
                        new DatagramPacket(datos, datos.length, servidor, PUERTO_SERVIDOR);
                envio.send(paquete);                                // UDP hacia el servidor
            }
        } catch (IOException e) {
            System.out.println("Error al enviar: " + e.getMessage());
        }
    }
}