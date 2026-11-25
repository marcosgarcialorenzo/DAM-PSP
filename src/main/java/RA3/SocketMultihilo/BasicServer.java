package RA3.SocketMultihilo;


import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Servidor TCP básico: escucha en el puerto indicado y crea un hilo
 * {@link Prua} para atender cada conexión aceptada.
 */
public class BasicServer {

    // Puerto TCP en el que el servidor espera las conexiones de los clientes.
    public static final int PORT = 4444;

    public static void main(String[] args) throws IOException {
        // Estas variables se pasan al hilo, pero se crean como null.
        // Prua las asigna cuando acepta la conexión del cliente.
        Socket socketCliente = null;
        BufferedReader entrada = null;
        PrintWriter salida = null;
        try {
            // Crea el socket del servidor y lo deja escuchando en PORT.
            ServerSocket socketServidor = new ServerSocket(PORT);
            System.out.println("Escuchando: " + socketServidor);

            // Bucle de aceptación: crea un nuevo hilo y lo inicia.
            // start() ejecuta run() en otro hilo; allí se espera una conexión
            // mediante accept(), sin bloquear directamente este bucle.
            while (true) {
                Prua pru = new Prua(socketServidor, socketCliente, entrada, salida);
                pru.start();
            }
        } catch (IOException e) {
            // Este error puede producirse, por ejemplo, si el puerto ya está
            // ocupado o si no se puede crear el socket del servidor.
            System.out.println("No puede escuchar en el puerto: " + PORT);
            System.exit(- 1);
        }
    }
}