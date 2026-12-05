import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main (String[] args) {
        try (ServerSocket socket = new ServerSocket(9090)) {
            while (true) {
                Socket cliente = socket.accept();
                Conexion usuarios = new Conexion(cliente);
                usuarios.start();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
