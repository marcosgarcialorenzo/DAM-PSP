package RA3.PracticaTCPMultiHilo;


import java.io.*;
import java.net.Socket;

/** Atiende la comunicación con un cliente en un hilo independiente. */
public class Worker extends Thread {

    // Cada Worker conserva el socket de su cliente para leer sus mensajes y responderle.
    private final Socket socketCliente;

    public Worker(Socket socketCliente) {
        this.socketCliente = socketCliente;
    }

    @Override
    public void run() {
        // El try-with-resources cierra automáticamente los flujos al terminar la atención.
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true)) {
            System.out.println("Cliente conectado: " + socketCliente);
            String str;
            // Se procesa una línea cada vez; readLine termina cuando el cliente cierra el flujo.
            while ((str = entrada.readLine()) != null) {
                System.out.println(socketCliente.getInetAddress().getHostAddress() + " - Cliente: " + str);
                // Devuelve al cliente el mismo texto; el autoFlush permite que lo reciba sin demora.
                salida.println(str);
                // "Adios" es el mensaje acordado para finalizar esta conversación.
                if (str.equals("Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        } finally {
            // Se informa de la desconexión tanto si el cliente se despide como si ocurre un error.
            System.out.println("Cliente desconectado: " + socketCliente.getInetAddress().getHostAddress());
        }
    }
}