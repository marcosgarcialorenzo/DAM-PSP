package RA3.PracticaTCPMultiHilo;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    final static int PORT = 4444;

    public static void main(String[] args) {
        try (ServerSocket socketServidor = new ServerSocket(PORT)) {
            while (true) {
                Socket socketCliente = socketServidor.accept();
                new Worker(socketCliente).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}