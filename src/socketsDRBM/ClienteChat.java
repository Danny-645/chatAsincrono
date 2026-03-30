package socketsDRBM;

import java.io.IOException;
import java.net.Socket;

/**
 * Cliente de chat TCP simple que se conecta a localhost en el puerto 6000 y lanza
 * los hilos Receptor y Emisor para manejar los mensajes entrantes y salientes.
 *
 * Ejecutar esta clase para conectar con el ServidorChat.
 * @author Daniel
 */
public class ClienteChat {
    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 6000;
        try {
            Socket socket = new Socket(host, puerto);
            System.out.println("Conectado al servidor.");

            // Lanzamos los hilos (misma lógica que el servidor)
            new Receptor(socket).start();
            new Emisor(socket).start();

        } catch (IOException e) {
            System.err.println("No se pudo conectar al servidor.");
        }
    }
}