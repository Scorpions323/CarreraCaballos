package es.etg.dam.Conexión;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Conexion {

    public static void enviar(String msg, Socket socket) throws IOException {
        DataOutputStream output = new DataOutputStream(socket.getOutputStream());
        output.writeUTF(msg);
    }

    public static void recibir(String msg, Socket socket) throws IOException {
        DataOutputStream input = new DataOutputStream(socket.getOutputStream());
        input.writeUTF(msg);
    }
}
