package socketsDRBM;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Hilo encargado del envío de mensajes capturados por consola.
 * @author Daniel
 */
class Emisor extends Thread {
    private Socket socket;
    private DataOutputStream salida;
    private BufferedReader teclado;

    public Emisor(Socket socket) {
        this.socket = socket;
        this.teclado = new BufferedReader(new InputStreamReader(System.in));
    }

    @Override
    public void run() {
        try {
            salida = new DataOutputStream(socket.getOutputStream());
            String mensaje;
            while (true) {
                System.out.print("> ");
                mensaje = teclado.readLine();
                salida.writeUTF(mensaje);
            }
        } catch (IOException e) {
            System.err.println("Error al enviar datos: " + e.getMessage());
        }
    }
}
