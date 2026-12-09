package RA3.Practica4;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Emisor extends Thread {

    private final DatagramSocket envio;
    private final String nick;
    private final String servidor;
    static final int PUERTO_SERVIDOR = 5000;

    public Emisor(DatagramSocket envio, String nick, String servidor) {
        this.envio = envio;
        this.nick = nick;
        this.servidor = servidor;
    }

    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            String linea = sc.nextLine();
            if (linea.equalsIgnoreCase("salir")) break;               // sale SOLO este usuario

            // TODO 1: monta el texto "nick: linea", pásalo a bytes (UTF-8),
            //         crea un DatagramPacket hacia (servidor, PUERTO_SERVIDOR) y envíalo con 'envio'
            String mensaje = nick + ": " + linea;
            byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
            DatagramPacket paquete = new DatagramPacket(datos, datos.length, servidor, PUERTO_SERVIDOR);
            try {
                envio.send(paquete);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}