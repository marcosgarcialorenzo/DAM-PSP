package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.*;

public class Server {

    // Puerto UDP donde el servidor recibe los datagramas enviados por los clientes.
    static final int PUERTO_CLIENTES = 5000;
    // Puerto UDP que usan los clientes para suscribirse al grupo multicast.
    static final int PUERTO_GRUPO = 12345;
    // Los datagramas enviados a esta direccion se distribuyen entre los miembros del grupo.
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        // entrada recibe mensajes individuales de los clientes.
        // salida publica los mensajes ya recibidos hacia todos los miembros del grupo.
        // try-with-resources cierra ambos sockets si el programa termina o lanza una excepcion.
        try (DatagramSocket entrada = new DatagramSocket(PUERTO_CLIENTES);
             MulticastSocket salida = new MulticastSocket()) {

            InetAddress grupo = InetAddress.getByName(IP_GRUPO);
            byte[] buffer = new byte[1024];
            System.out.println("Servidor del chat escuchando en el puerto " + PUERTO_CLIENTES);

            while (true) {
                DatagramPacket recibido = new DatagramPacket(buffer, buffer.length);
                // receive espera un mensaje de cualquier cliente y bloquea el hilo mientras no llega.
                entrada.receive(recibido);

                // Se reenvian exactamente los bytes utiles recibidos, sin convertirlos a String.
                // Evitar la conversion de ida y vuelta conserva tildes, enes y otros caracteres UTF-8.
                DatagramPacket reenvio = new DatagramPacket(
                        recibido.getData(), recibido.getLength(), grupo, PUERTO_GRUPO);
                salida.send(reenvio);
            }
        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}