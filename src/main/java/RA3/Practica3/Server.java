package RA3.Practica3;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static final int PORT = 4444;

    public static void main(String[] args) {
        // Chat compartido por todos los Worker. Su sincronizacion mantiene segura
        // la lista de buzones y evita perder mensajes si varios usuarios escriben a la vez.
        Chat chat = new Chat();

        // ServerSocket espera conexiones entrantes en el puerto; no atiende por si solo a los clientes.
        try (ServerSocket socketServidor = new ServerSocket(PORT)) {
            System.out.println("Escuchando: " + socketServidor);

            while (true) {
                // accept bloquea el hilo servidor hasta que un cliente intenta conectarse.
                Socket socketCliente = socketServidor.accept();
                System.out.println("Conexión aceptada: " + socketCliente);
                // Cada Worker usa su propio socket y comparte chat con el resto de usuarios.
                // start crea un hilo independiente para que accept pueda seguir esperando conexiones.
                new Worker(socketCliente, chat).start();
            }
        } catch (IOException e) {
            System.out.println("No puede escuchar en el puerto: " + PORT);
            System.exit(-1);
        }
    }
}