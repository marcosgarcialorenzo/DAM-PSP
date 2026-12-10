package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    static final int PUERTO_GRUPO = 12345;
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // UN solo Scanner para todo el programa
        System.out.print("Tu nombre: ");
        String nick = sc.nextLine();

        try (DatagramSocket envio = new DatagramSocket();                      // para ENVIAR al servidor
             MulticastSocket grupoSocket = new MulticastSocket(PUERTO_GRUPO)) { // para RECIBIR del grupo

            InetAddress grupo = InetAddress.getByName(IP_GRUPO);
            InetAddress servidor = InetAddress.getByName("localhost");
            grupoSocket.joinGroup(grupo);      // nos unimos al "grupo de WhatsApp"

            Receptor receptor = new Receptor(grupoSocket);
            Emisor emisor = new Emisor(envio, nick, servidor, sc);

            receptor.start();                  // start(), NO run(): crea un hilo nuevo
            emisor.start();

            try {
                // El main espera a que el usuario escriba "salir".
                // Sin este join, el try terminaría ya y cerraría los sockets.
                emisor.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            grupoSocket.leaveGroup(grupo);     // abandonamos el grupo
            // Al acabar el try se cierra grupoSocket: el receive() del Receptor
            // lanza una SocketException y ese hilo termina solo.
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}