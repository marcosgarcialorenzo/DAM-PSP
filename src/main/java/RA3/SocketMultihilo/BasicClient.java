package RA3.SocketMultihilo;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

/**
 * Cliente de consola que se conecta al servidor local en el puerto 4444.
 * Envía al servidor cada línea escrita y muestra la respuesta que recibe.
 */
public class BasicClient {

    public static void main(String[] args) throws IOException {
        // Estos objetos representan la conexión y los canales de comunicación.
        // Se inicializan a null porque solo se pueden crear después de abrir el socket.
        Socket socketCliente = null;
        BufferedReader entrada = null;
        PrintWriter salida = null;

        try {
            // Abre una conexión TCP con un servidor que se ejecuta en esta misma
            // máquina ("localhost") y que escucha en el puerto 4444.
            socketCliente = new Socket("localhost", 4444);

            // Convierte los bytes que llegan desde el servidor en caracteres
            // y permite leerlos por líneas con readLine().
            entrada = new BufferedReader(
                    new InputStreamReader(socketCliente.getInputStream()));

            // Convierte los caracteres que se envían al servidor en bytes.
            // El true activa el vaciado automático tras cada println(), por lo que
            // el mensaje se transmite sin tener que llamar explícitamente a flush().
            salida = new PrintWriter(
                    new BufferedWriter(
                            new OutputStreamWriter(socketCliente.getOutputStream())), true);
        } catch (IOException e) {
            // Si no se puede abrir la conexión o sus canales, se informa del error
            // y se termina el proceso con un código distinto de cero.
            System.err.println("No puede establecer canales de E/S para la conexión");
            System.exit(- 1);
        }

        // Scanner obtiene desde la consola lo que escribe la persona que ejecuta
        // el cliente. Se usa después para enviar los mensajes al servidor.
        Scanner stdIn = new Scanner(System.in);

        String linea;

        try {
            while (true) {
                // 1. Espera una línea escrita en la consola.
                linea = stdIn.nextLine();

                // 2. Envía esa línea por el canal de salida del socket.
                salida.println(linea);

                // 3. Espera una línea de respuesta del servidor.
                // readLine() se queda esperando hasta recibir un salto de línea
                // o hasta que el otro extremo cierre la conexión. En ese último
                // caso devuelve null; este código no comprueba ese valor antes
                // de llamar a equals().
                linea = entrada.readLine();

                // 4. Muestra en la consola la respuesta recibida.
                System.out.println("Respuesta servidor: " + linea);

                // 5. Si el servidor devuelve exactamente "Adios", acaba el bucle.
                if (linea.equals("Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            // Informa de los errores de lectura que puedan ocurrir durante
            // el intercambio.
            System.out.println("IOException: " + e.getMessage());
        }

        // Cierra los canales y el socket para liberar los recursos de la conexión.
        // También se cierra el Scanner, que está asociado a System.in.
        salida.close();
        entrada.close();
        stdIn.close();
        socketCliente.close();
    }
}