package RA3.Practica3;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        try (Socket socketCliente = new Socket("localhost", 4444);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true);
             Scanner stdIn = new Scanner(System.in)) {

            // Hilo que escucha al servidor (mensajes de los demás)
            Thread lector = new Thread(() -> {
                try {
                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        System.out.println(linea);
                        if (linea.equals("Adios")) {
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Error de lectura: " + e.getMessage());
                }
            });
            lector.start();

            // Hilo principal: teclado -> servidor
            while (stdIn.hasNextLine()) {
                String linea = stdIn.nextLine();
                salida.println(linea);
                if (linea.equals("Adios")) {
                    break;
                }
            }
            lector.join();

        } catch (IOException | InterruptedException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }
}