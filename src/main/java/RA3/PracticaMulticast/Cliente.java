package RA3.PracticaMulticast;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    // Puerto de la red multicast donde se reciben los mensajes publicados por el servidor.
    static final int PUERTO_GRUPO = 12345;
    // Direccion de grupo UDP: todos los clientes que se unan recibiran los mismos datagramas.
    static final String IP_GRUPO = "225.0.0.1";

    public static void main(String[] args) {
        // Un unico Scanner permite leer todos los mensajes desde la consola del cliente.
        // No se crea otro dentro del hilo para evitar que dos lecturas compitan por la misma entrada.
        Scanner sc = new Scanner(System.in);
        System.out.print("Tu nombre: ");
        String nick = sc.nextLine();

        // DatagramSocket permite enviar datagramas sin mantener una conexion TCP.
        // MulticastSocket permite unirse a un grupo y recibir los mensajes destinados a ese grupo.
        // try-with-resources garantiza que ambos sockets se cierren al finalizar el bloque.
        try (DatagramSocket envio = new DatagramSocket();
             MulticastSocket grupoSocket = new MulticastSocket(PUERTO_GRUPO)) {

            InetAddress grupo = InetAddress.getByName(IP_GRUPO);
            InetAddress servidor = InetAddress.getByName("localhost");
            // joinGroup registra este cliente en el grupo para que la red de bucle local
            // entregue a este proceso las publicaciones realizadas en esa direccion.
            grupoSocket.joinGroup(grupo);

            // Cada hilo se encarga de una operacion independiente:
            // Receptor espera mensajes entrantes y Emisor espera texto escrito por el usuario.
            Receptor receptor = new Receptor(grupoSocket);
            Emisor emisor = new Emisor(envio, nick, servidor, sc);

            // start() inicia el metodo run() en un hilo nuevo. run() directamente bloquearia el main.
            receptor.start();
            emisor.start();

            try {
                // El hilo principal espera a que termine Emisor. Esto ocurre cuando el usuario escribe
                // "salir"; de este modo los sockets no se cierran antes de que finalice el hilo de entrada.
                emisor.join();
            } catch (InterruptedException e) {
                // Se restaura la interrupcion para que las partes superiores del programa puedan verla.
                Thread.currentThread().interrupt();
            }

            // Se deja el grupo antes de cerrar los recursos.
            // Cuando el socket se cierre al salir del try, la recepcion bloqueada en el otro hilo
            // fallara con IOException y Receptor terminara su bucle.
            grupoSocket.leaveGroup(grupo);
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}