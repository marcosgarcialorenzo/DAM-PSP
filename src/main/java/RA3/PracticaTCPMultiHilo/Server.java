package RA3.PracticaTCPMultiHilo;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/** Acepta conexiones TCP y delega cada cliente a un hilo Worker. */
public class Server {

    // Puerto en el que el servidor espera conexiones de los clientes.
    final static int PORT = 4444;

    public static void main(String[] args) {
        // El socket servidor queda escuchando y se cerrará automáticamente al salir del try.
        try (ServerSocket socketServidor = new ServerSocket(PORT)) {
            while (true) {
                // accept() espera hasta que se conecte un cliente y devuelve su canal de comunicación.
                Socket socketCliente = socketServidor.accept();
                // Un hilo por cliente permite atender varias conexiones sin bloquear nuevas aceptaciones.
                new Worker(socketCliente).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}