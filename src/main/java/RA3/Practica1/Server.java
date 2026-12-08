package RA3.Practica1;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    final static int PORT = 4444;

    public static void main(String[] args) {
        try (ServerSocket socketServidor = new ServerSocket(PORT)) {

            while (true) {
                Socket socketCliente = socketServidor.accept();
                try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true)) {
                    System.out.println("Cliente conectado: " + socketCliente.getInetAddress().getHostAddress());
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
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}