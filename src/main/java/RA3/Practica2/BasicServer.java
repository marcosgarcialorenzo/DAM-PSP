package RA3.Practica2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class BasicServer {

    public static final int PORT = 4444;

    public static void main(String[] args) {
        try (ServerSocket socketServidor = new ServerSocket(PORT)) {
            System.out.println("Escuchando: " + socketServidor);

            // El hilo principal solo acepta conexiones.
            // Cada cliente aceptado se entrega a un hilo propio.
            while (true) {
                Socket socketCliente = socketServidor.accept();
                System.out.println("Conexión aceptada: " + socketCliente);
                new Worker(socketCliente).start();
            }
        } catch (IOException e) {
            System.out.println("No puede escuchar en el puerto: " + PORT);
            System.exit(-1);
        }
    }
}