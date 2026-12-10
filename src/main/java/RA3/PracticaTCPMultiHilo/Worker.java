package RA3.PracticaTCPMultiHilo;


import java.io.*;
import java.net.Socket;

public class Worker extends Thread {

    private final Socket socketCliente;

    public Worker(Socket socketCliente) {
        this.socketCliente = socketCliente;
    }

    @Override
    public void run() {
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
             PrintWriter salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true)) {
            System.out.println("Cliente conectado: " + socketCliente);
            String str;
            while ((str = entrada.readLine()) != null) {
                System.out.println(socketCliente.getInetAddress().getHostAddress() + " - Cliente: " + str);
                salida.println(str);
                if (str.equals("Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        } finally {
            System.out.println("Cliente desconectado: " + socketCliente.getInetAddress().getHostAddress());
        }
    }
}