package socketsDRBM;

import java.io.IOException;
import java.net.*;

/**
 * Servidor de chat TCP simple que escucha en el puerto 6000, acepta una conexión de cliente
 * y lanza los hilos Receptor y Emisor para manejar los mensajes entrantes y salientes.
 *
 * Ejecutar esta clase para iniciar el servidor de chat.
 * @author Daniel
 */
public class ServidorChat {
    public static void main(String[] args) {
        int puerto = 6000;
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado. Esperando cliente...");
            Socket cliente = servidor.accept();
            System.out.println("Cliente conectado desde: " + cliente.getInetAddress());

            // Lanzamos los hilos
            new Receptor(cliente).start();
            new Emisor(cliente).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}