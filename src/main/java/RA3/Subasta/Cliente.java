package RA3.Subasta;

import java.io.*;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    static final int PUERTO_SERVIDOR = 6000;
    static final int PUERTO_GRUPO = 12346;
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        // UN solo Scanner
        System.out.print("Tu nombre: ");
        String nombre = sc.nextLine();

        try (Socket socket = new Socket("localhost", PUERTO_SERVIDOR);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
             MulticastSocket grupoSocket = new MulticastSocket(PUERTO_GRUPO)) {

            InetAddress grupo = InetAddress.getByName(IP_GRUPO);
            grupoSocket.joinGroup(grupo);                       // sin esto no llegan los anuncios

            new ReceptorAnuncios(grupoSocket).start();          // hilo 2: oídos

            salida.println(nombre);                             // presentación
            System.out.println("Servidor: " + entrada.readLine());

            // main = hilo 1: teclado -> TCP. Cada línea enviada recibe UNA respuesta.
            while (true) {
                String linea = sc.nextLine();
                salida.println(linea);
                String respuesta = entrada.readLine();
                if (respuesta == null) {                        // el servidor cerró
                    System.out.println("El servidor cerró la conexión");
                    break;
                }
                System.out.println("Servidor: " + respuesta);
                if (linea.equalsIgnoreCase("SALIR")) break;
            }

            grupoSocket.leaveGroup(grupo);
            // Al cerrar el try, grupoSocket se cierra y el ReceptorAnuncios termina solo
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}