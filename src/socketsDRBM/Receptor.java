package socketsDRBM;

import java.io.*;
import java.net.*;

/**
 * Hilo encargado de la recepción de mensajes de forma asíncrona.
 * @author Daniel
 */
class Receptor extends Thread {
    private Socket socket;
    private DataInputStream entrada;

    public Receptor(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            entrada = new DataInputStream(socket.getInputStream());
            String mensaje;
            while (true) {
                mensaje = entrada.readUTF();
                System.out.println("\n[Mensaje recibido]: " + mensaje);
                System.out.print("> "); // Prompt para el envío
            }
        } catch (IOException e) {
            System.err.println("Conexión finalizada por el otro extremo.");
        }
    }
}
