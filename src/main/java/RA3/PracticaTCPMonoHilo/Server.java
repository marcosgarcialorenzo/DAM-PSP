package RA3.PracticaTCPMonoHilo;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

/** Servidor TCP que atiende a los clientes de uno en uno en el hilo principal. */
public class Server {

    // Puerto de escucha: el cliente debe conectarse al mismo puerto.
    final static int PORT = 4444;

    public static void main(String[] args) {
        // ServerSocket mantiene abierto el puerto; try-with-resources lo cierra al salir.
        try (ServerSocket socketServidor = new ServerSocket(PORT)) {

            while (true) {
                // accept() espera una conexión. Mientras se atienda este cliente,
                // el servidor no aceptará otra, ya que esta práctica es monohilo.
                Socket socketCliente = socketServidor.accept();
                // Los flujos convierten los datos del socket en texto, línea a línea.
                try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true)) {
                    System.out.println("Cliente conectado: " + socketCliente);
                    String str;
                    // Lee mensajes hasta que el cliente cierre la conexión o envíe "Adios".
                    while ((str = entrada.readLine()) != null) {
                        System.out.println(socketCliente + " - Cliente: " + str);
                        // Devuelve cada mensaje recibido; autoFlush envía la línea sin esperar al buffer.
                        salida.println(str);
                        // "Adios" es el mensaje acordado para terminar la conversación actual.
                        if (str.equals("Adios")) {
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.out.println("IOException: " + e.getMessage());
                } finally {
                    // Se registra la desconexión incluso si la comunicación terminó por un error.
                    System.out.println("Cliente desconectado: " + socketCliente);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}