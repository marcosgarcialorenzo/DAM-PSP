package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.*;

public class Server {

    static final int PUERTO_CLIENTES = 5000;      // aquí llegan los mensajes de los clientes (UDP)
    static final int PUERTO_GRUPO = 12345;        // puerto del grupo multicast (el del código base)
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        // try-with-resources: cierra los dos sockets al salir
        try (DatagramSocket entrada = new DatagramSocket(PUERTO_CLIENTES);
             MulticastSocket salida = new MulticastSocket()) {

            InetAddress grupo = InetAddress.getByName(IP_GRUPO);
            byte[] buffer = new byte[1024];
            System.out.println("Servidor del chat escuchando en el puerto " + PUERTO_CLIENTES);

            while (true) {
                DatagramPacket recibido = new DatagramPacket(buffer, buffer.length);
                entrada.receive(recibido); // BLOQUEA hasta que llega un mensaje de algún cliente

                // Reenviamos SOLO los bytes recibidos (getLength), sin convertirlos a String:
                // así no hay problemas con tildes ni ñ.
                DatagramPacket reenvio = new DatagramPacket(
                        recibido.getData(), recibido.getLength(), grupo, PUERTO_GRUPO);
                salida.send(reenvio);
            }
        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}