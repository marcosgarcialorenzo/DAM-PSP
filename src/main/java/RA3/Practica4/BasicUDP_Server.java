package RA3.Practica4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class BasicUDP_Server {

    public static void main(String[] args) throws Exception {

        // Buffer para recibir el datagrama
        byte[] bufer = new byte[1024];

        try (DatagramSocket socket = new DatagramSocket(12345)) {
            System.out.println("Esperando datagrama en el puerto " + socket.getLocalPort() + "...");
            while (true) {
                DatagramPacket datagramaRecibido = new DatagramPacket(bufer, bufer.length);
                socket.receive(datagramaRecibido);
                String mensajeRecibido = new String(
                        datagramaRecibido.getData(),
                        datagramaRecibido.getOffset(),
                        datagramaRecibido.getLength(),
                        StandardCharsets.UTF_8);

                System.out.println("Número de bytes recibidos: " + datagramaRecibido.getLength());
                System.out.println("Contenido del paquete: " + mensajeRecibido);
                System.out.println("Puerto origen del mensaje: " + datagramaRecibido.getPort());
                System.out.println("IP de origen: "
                        + datagramaRecibido.getAddress().getHostAddress());
                System.out.println("Puerto destino del mensaje: " + socket.getLocalPort());
                if (mensajeRecibido.equalsIgnoreCase("Adios")) {
                    break;
                }
            }
        }

        InetAddress destino = InetAddress.getLocalHost();
        int port = 12345;

        try (DatagramSocket socket = new DatagramSocket();
             Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println("Escribe mensajes para enviar a " + destino.getHostAddress()
                    + ":" + port + ". Escribe Adios para terminar.");
            while (teclado.hasNextLine()) {
                String texto = teclado.nextLine();
                byte[] mensaje = texto.getBytes(StandardCharsets.UTF_8);
                DatagramPacket datagrama = new DatagramPacket(
                        mensaje, mensaje.length, destino, port);
                socket.send(datagrama);
                System.out.println("Enviado: " + texto);
                if (texto.equalsIgnoreCase("Adios")) {
                    break;
                }
            }
        }
    }
}
