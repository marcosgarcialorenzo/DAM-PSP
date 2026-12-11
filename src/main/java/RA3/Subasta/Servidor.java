package RA3.Subasta;

import java.io.IOException;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    static final int PUERTO = 6000;
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO);
             MulticastSocket multicast = new MulticastSocket()) {

            Subasta subasta = new Subasta();                     // UNA sola, compartida por todos
            Anunciador anunciador = new Anunciador(multicast, InetAddress.getByName(IP_GRUPO));

            new ConsolaServidor(subasta, anunciador).start();    // hilo que lee "cerrar"
            new Temporizador(subasta, anunciador).start();       // bonus
            System.out.println("Subasta abierta en el puerto " + PUERTO + ". Escribe 'cerrar' para terminar.");

            while (true) {
                Socket cliente = serverSocket.accept();          // BLOQUEA hasta que llega un cliente
                new Worker(cliente, subasta, anunciador).start(); // start(), NO run()
            }
        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}