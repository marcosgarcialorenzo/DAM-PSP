package RA3.PracticaTCPMonoHilo;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        try (Socket socketCliente = new Socket("localhost", 4444);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true);
             Scanner sc = new Scanner(System.in)) {
            String linea;
            while (true) {
                linea = sc.nextLine();
                salida.println(linea);
                linea = entrada.readLine();
                if (linea == null) { // el servidor cerró la conexión
                    System.out.println("El servidor cerró la conexión");
                    break;
                }
                System.out.println("Respuesta servidor: " + linea);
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