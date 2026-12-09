package RA3.Practica4;

import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Cliente {

    static final int PUERTO_SERVIDOR = 5000;
    static final int PUERTO_GRUPO = 12345;
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tu nombre: ");
        String nick = sc.nextLine();

        try (DatagramSocket envio = new DatagramSocket();                 // para ENVIAR al servidor (puerto libre)
             MulticastSocket grupoSocket = new MulticastSocket(PUERTO_GRUPO)) { // para RECIBIR del grupo

            InetAddress grupo = InetAddress.getByName(IP_GRUPO);
            InetAddress servidor = InetAddress.getByName("localhost");
            grupoSocket.joinGroup(grupo);                                 // nos "unimos al grupo de WhatsApp"

            // Hilo receptor: el main se bloquea en nextLine(), así que recibir va aparte
            Thread receptor = new Thread(new Receptor(grupoSocket));
            receptor.start();                                             // start(), NO run()

            while (true) {
                String linea = sc.nextLine();
                if (linea.equalsIgnoreCase("salir")) break;               // sale SOLO este usuario

                // TODO 1: monta el texto "nick: linea", pásalo a bytes (UTF-8),
                //         crea un DatagramPacket hacia (servidor, PUERTO_SERVIDOR) y envíalo con 'envio'
                String mensaje = nick + ": " + linea;
                byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
                DatagramPacket paquete = new DatagramPacket(datos, datos.length, servidor, PUERTO_SERVIDOR);
                envio.send(paquete);
            }

            grupoSocket.leaveGroup(grupo);
            // Al salir del try se cierra grupoSocket y el receive() del hilo receptor
            // lanza una excepción: es lo que lo desbloquea.
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}