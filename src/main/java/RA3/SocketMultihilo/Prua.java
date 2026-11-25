package RA3.SocketMultihilo;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Hilo que atiende la comunicación con un cliente: acepta una conexión,
 * recibe líneas y devuelve cada línea como respuesta.
 */
public class Prua extends Thread {

    // Socket compartido por los hilos para aceptar conexiones entrantes.
    private ServerSocket socketServidor;

    // Socket dedicado a la conexión aceptada para este cliente.
    private Socket socketCliente;

    // Canal de lectura y canal de escritura de la conexión con el cliente.
    private BufferedReader entrada;
    private PrintWriter salida;

    public Prua(ServerSocket socketServidor, Socket socketCliente, BufferedReader entrada, PrintWriter salida) {
        // Guarda las referencias recibidas. En BasicServer, socketCliente,
        // entrada y salida se pasan inicialmente como null; run() las crea
        // después de aceptar una conexión.
        this.socketServidor = socketServidor;
        this.socketCliente = socketCliente;
        this.entrada = entrada;
        this.salida = salida;
    }

    @Override
    public void run() {
        try {
            // accept() espera (bloquea este hilo) hasta que un cliente se conecta.
            // Al aceptarlo, devuelve un Socket específico para esa comunicación.
            socketCliente = socketServidor.accept();
            System.out.println("Conexión aceptada: " + socketCliente);

            // Prepara un lector de texto para recibir del cliente mensajes
            // separados por líneas.
            entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));

            // Prepara un escritor de texto para enviar respuestas al cliente.
            // El true hace que cada println() se envíe inmediatamente.
            salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true);

            // Atiende mensajes de este cliente hasta recibir "Adios".
            while (true) {
                // 1. Lee una línea enviada por el cliente.
                // Si el cliente cierra la conexión, readLine() devuelve null;
                // el código posterior no comprueba ese valor antes de equals().
                String str = entrada.readLine();

                // 2. La registra en la consola del servidor.
                System.out.println("Cliente: " + str);

                // 3. Devuelve exactamente la misma línea: esto es un servidor eco.
                salida.println(str);

                // 4. La respuesta "Adios" indica que termina el intercambio.
                if (str.equals("Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            // Muestra los errores ocurridos al aceptar o leer desde la conexión.
            System.out.println("IOException: " + e.getMessage());
        }
        try {
            // Cierra los recursos asociados a la comunicación y el socket cliente.
            // Este bloque presupone que los canales ya se inicializaron; si accept()
            // o su inicialización fallan antes, alguno todavía podría ser null.
            salida.close();
            entrada.close();
            socketCliente.close();

            // También se cierra el ServerSocket compartido. Por tanto, tras
            // ejecutar este cierre el servidor deja de poder aceptar conexiones
            // nuevas, aunque BasicServer mantenga su bucle de creación de hilos.
            socketServidor.close();
        } catch (IOException e) {
            // Convierte el fallo durante el cierre en una excepción no comprobada.
            throw new RuntimeException(e);
        }
    }
}