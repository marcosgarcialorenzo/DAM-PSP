package RA3.PracticaTCPMonoHilo;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

/** Se conecta al servidor y permite intercambiar mensajes de texto desde la consola. */
public class Cliente {

    public static void main(String[] args) {
        // Abre la conexión con el servidor local en el puerto en el que está escuchando.
        try (Socket socketCliente = new Socket("localhost", 4444);
             // Los flujos de texto permiten enviar y recibir mensajes delimitados por líneas.
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                              new OutputStreamWriter(socketCliente.getOutputStream())), true);
             // Scanner obtiene los mensajes que el usuario escribe por teclado.
             Scanner sc = new Scanner(System.in)) {
            String linea;
            while (true) {
                linea = sc.nextLine();
                // Envía el mensaje al servidor; println y autoFlush hacen que se transmita inmediatamente.
                salida.println(linea);
                // Espera la respuesta del servidor antes de pedir y enviar el siguiente mensaje.
                linea = entrada.readLine();
                if (linea == null) { // el servidor cerró la conexión
                    System.out.println("El servidor cerró la conexión");
                    break;
                }
                System.out.println("Respuesta servidor: " + linea);
                // Si el servidor devuelve "Adios", se termina el intercambio y se cierra el socket.
                if (linea.equals("Adios")) {
                    break;
                }
            }
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}