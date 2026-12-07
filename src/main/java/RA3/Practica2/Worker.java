package RA3.Practica2;

import java.io.*;
import java.net.Socket;

public class Worker extends Thread {

    private final Socket socketCliente;

    public Worker(Socket socketCliente) {
        this.socketCliente = socketCliente;
    }

    @Override
    public void run() {
        // try-with-resources cierra automáticamente canales y socket del cliente.
        // NO se cierra el ServerSocket: sigue atendiendo a otros clientes.
        try (BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     new BufferedWriter(
                             new OutputStreamWriter(socketCliente.getOutputStream())), true)) {

            String str;
            // readLine() devuelve null si el cliente cierra la conexión.
            while ((str = entrada.readLine()) != null) {
                System.out.println(getName() + " - Cliente: " + str);
                salida.println(str);

                if (str.equals("Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        } finally {
            try {
                socketCliente.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el socket: " + e.getMessage());
            }
            System.out.println("Cliente desconectado: " + getName());
        }
    }
}