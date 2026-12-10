package RA3.Practica3;

import java.io.*;
import java.net.Socket;
import java.util.Queue;

public class Worker extends Thread {

    private final Socket socketCliente;
    // Referencia al objeto compartido que distribuye los mensajes entre los clientes.
    private final Chat chat;

    public Worker(Socket socketCliente, Chat chat) {
        this.socketCliente = socketCliente;
        this.chat = chat;
    }

    @Override
    public void run() {
        // Los flujos se crean a partir del socket: entrada recibe texto del cliente
        // y salida envia texto desde el servidor hacia ese cliente.
        try (BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true)) {

            // Al unirse se registra una cola propia para los mensajes destinados a este cliente.
            Queue<String> buzon = chat.unirse();

            // Hilo consumidor: lee mensajes de la cola propia y los escribe en el socket.
            // Solo este hilo escribe en salida para este cliente, evitando intercalaciones.
            Thread consumidor = new Thread(() -> {
                try {
                    String msg;
                    while (!(msg = chat.consumir(buzon)).equals(Chat.FIN)) {
                        salida.println(msg);
                    }
                    // FIN indica al cliente que el servidor ya termino su parte; Adios es el texto visible.
                    salida.println("Adios");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            consumidor.start();

            // Hilo principal del Worker, productor: lee la entrada enviada por este cliente.
            String str;
            while ((str = entrada.readLine()) != null) {
                System.out.println(getName() + " - Cliente: " + str);
                // Adios indica que este cliente quiere desconectarse y no se publica en el chat.
                if (str.equals("Adios")) {
                    break;
                }
                // Se anade el nombre del hilo para que los demas sepan quien envio el mensaje.
                chat.producir(getName() + ": " + str, buzon);
            }

            // salir elimina al cliente del chat y anade FIN al buzon para terminar al consumidor.
            chat.salir(buzon);
            // join espera a que el consumidor envie Adios antes de cerrar los flujos del socket.
            consumidor.join();

        } catch (IOException | InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Cliente desconectado: " + getName());
        }
    }
}