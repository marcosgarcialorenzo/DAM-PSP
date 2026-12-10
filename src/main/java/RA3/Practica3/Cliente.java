package RA3.Practica3;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        // try-with-resources mantiene abiertos los recursos y los cierra al finalizar.
        // Socket es la conexion TCP; entrada lee respuestas y salida envia texto al servidor.
        try (Socket socketCliente = new Socket("localhost", 4444);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true);
             Scanner stdIn = new Scanner(System.in)) {

            // Este hilo permite seguir escuchando mientras el hilo principal espera texto del teclado.
            // Sin un hilo aparte, readLine() bloquearia la lectura del usuario.
            Thread lector = new Thread(() -> {
                try {
                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        System.out.println(linea);
                        // Adios es la confirmacion de que el servidor termino la conexion.
                        if (linea.equals("Adios")) {
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Error de lectura: " + e.getMessage());
                }
            });
            lector.start();

            // El hilo principal lee desde la consola y envia cada linea al servidor por TCP.
            while (stdIn.hasNextLine()) {
                String linea = stdIn.nextLine();
                salida.println(linea);
                // El cliente solicita salir y deja de enviar nuevas lineas.
                if (linea.equals("Adios")) {
                    break;
                }
            }
            // Espera a que el hilo lector termine antes de cerrar el socket y otros recursos.
            lector.join();

        } catch (IOException | InterruptedException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }
}