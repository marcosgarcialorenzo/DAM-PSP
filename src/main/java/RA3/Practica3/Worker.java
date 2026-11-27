package RA3.Practica3;

import java.io.*;
import java.net.Socket;
import java.util.Queue;

public class Worker extends Thread {

    private final Socket socketCliente;
    private final Chat chat;

    public Worker(Socket socketCliente, Chat chat) {
        this.socketCliente = socketCliente;
        this.chat = chat;
    }

    @Override
    public void run() {
        try (BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true)) {

            Queue<String> buzon = chat.unirse();

            // Mitad CONSUMIDORA: chat -> cliente (solo este hilo escribe en 'salida')
            Thread consumidor = new Thread(() -> {
                try {
                    String msg;
                    while (!(msg = chat.consumir(buzon)).equals(Chat.FIN)) {
                        salida.println(msg);
                    }
                    salida.println("Adios");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            consumidor.start();

            // Mitad PRODUCTORA: cliente -> chat
            String str;
            while ((str = entrada.readLine()) != null) {
                System.out.println(getName() + " - Cliente: " + str);
                if (str.equals("Adios")) {
                    break;
                }
                chat.producir(getName() + ": " + str, buzon);
            }

            chat.salir(buzon);   // avisa al consumidor
            consumidor.join();   // esperamos a que mande el Adios antes de cerrar el socket

        } catch (IOException | InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Cliente desconectado: " + getName());
        }
    }
}