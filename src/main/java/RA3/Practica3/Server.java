package RA3.Practica3;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static final int PORT = 4444;

    public static void main(String[] args) {
        Chat chat = new Chat();

        try (ServerSocket socketServidor = new ServerSocket(PORT)) {
            System.out.println("Escuchando: " + socketServidor);

            while (true) {
                Socket socketCliente = socketServidor.accept();
                System.out.println("Conexión aceptada: " + socketCliente);
                new Worker(socketCliente, chat).start();
            }
        } catch (IOException e) {
            System.out.println("No puede escuchar en el puerto: " + PORT);
            System.exit(-1);
        }
    }
}