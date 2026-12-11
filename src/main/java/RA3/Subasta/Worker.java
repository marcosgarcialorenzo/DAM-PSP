package RA3.Subasta;

import java.io.*;
import java.net.Socket;

public class Worker extends Thread {
    private final Socket socket;
    private final Subasta subasta;
    private final Anunciador anunciador;

    public Worker(Socket socket, Subasta subasta, Anunciador anunciador) {
        this.socket = socket;
        this.subasta = subasta;
        this.anunciador = anunciador;
    }

    @Override
    public void run() {
        // try-with-resources: cierra flujos y, con ellos, el socket
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true)) {

            String nombre = entrada.readLine();            // 1.º mensaje: el nombre
            if (nombre == null) return;                    // el cliente se fue sin presentarse
            salida.println("Bienvenido " + nombre + ". Mejor puja actual: " + subasta.getMejorPuja());

            String linea;
            while ((linea = entrada.readLine()) != null) {
                if (linea.equalsIgnoreCase("SALIR")) {
                    salida.println("Adios");
                    break;
                }

                String[] partes = linea.trim().split("\\s+");
                if (partes.length == 2 && partes[0].equalsIgnoreCase("PUJA")) {
                    try {
                        int cantidad = Integer.parseInt(partes[1]);   // puede lanzar NumberFormatException
                        if (subasta.pujar(nombre, cantidad)) {
                            salida.println("OK");
                            anunciador.anunciar("NUEVA PUJA: " + nombre + " " + cantidad);
                        } else if (!subasta.isAbierta()) {
                            salida.println("RECHAZADA: subasta cerrada");
                        } else {
                            salida.println("RECHAZADA: " + subasta.getMejorPuja());
                        }
                    } catch (NumberFormatException e) {
                        salida.println("ERROR: la cantidad no es un número");
                    }
                } else {
                    salida.println("ERROR: comando desconocido");
                }
            }
        } catch (IOException e) {
            System.out.println("Error con un cliente: " + e.getMessage());
        }
    }
}