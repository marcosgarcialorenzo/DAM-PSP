package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Emisor extends Thread {

    // Puerto donde el servidor escucha los mensajes que le envian los clientes.
    static final int PUERTO_SERVIDOR = 5000;

    private final DatagramSocket envio;
    private final String nick;
    // La direccion de destino se guarda como InetAddress porque DatagramPacket la necesita en ese tipo.
    private final InetAddress servidor;
    // Se reutiliza el Scanner del main para que el hilo lea exactamente la entrada de la consola.
    private final Scanner sc;

    public Emisor(DatagramSocket envio, String nick, InetAddress servidor, Scanner sc) {
        this.envio = envio;
        this.nick = nick;
        this.servidor = servidor;
        this.sc = sc;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // nextLine bloquea este hilo hasta que el usuario pulsa Intro.
                String linea = sc.nextLine();
                // La comprobacion es insensible a mayusculas y termina el hilo Emisor,
                // pero no obliga directamente a cerrar los otros componentes.
                if (linea.equalsIgnoreCase("salir")) break;

                // El nick identifica visualmente al remitente dentro del contenido del mensaje.
                String mensaje = nick + ": " + linea;
                // UTF-8 conserva correctamente caracteres como tildes y enes al transportar el texto.
                byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
                // DatagramPacket contiene los datos y el destino: direccion del servidor y su puerto UDP.
                DatagramPacket paquete =
                        new DatagramPacket(datos, datos.length, servidor, PUERTO_SERVIDOR);
                // send entrega el datagrama al servidor por UDP; no existe confirmacion TCP del destinatario.
                envio.send(paquete);
            }
        } catch (IOException e) {
            System.out.println("Error al enviar: " + e.getMessage());
        }
    }
}