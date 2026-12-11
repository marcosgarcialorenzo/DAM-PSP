package RA3.PracticaTCPMultiHilo;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

/** Se conecta al servidor local y permite intercambiar mensajes desde la consola. */
public class Cliente {

    public static void main(String[] args) {
        // El cliente conecta con el servidor en el mismo equipo y en el puerto que este escucha.
        try (Socket socketCliente = new Socket("localhost", 4444);
             // Los flujos de texto facilitan enviar y recibir mensajes terminados en salto de línea.
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true);
             // Scanner lee los mensajes que la persona escribe en la consola.
             Scanner sc = new Scanner(System.in)) {
            String linea;
            while (true) {
                linea = sc.nextLine();
                // Envía el mensaje al servidor; println y autoFlush hacen que se transmita inmediatamente.
                salida.println(linea);
                // Espera la respuesta correspondiente antes de leer el siguiente mensaje de consola.
                linea = entrada.readLine();
                if (linea == null) { // el servidor cerró la conexión
                    System.out.println("El servidor cerró la conexión");
                    break;
                }
                System.out.println("Respuesta servidor: " + linea);
                // El servidor devuelve "Adios" como eco; al recibirlo termina el bucle del cliente.
                if (linea.equals("Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}