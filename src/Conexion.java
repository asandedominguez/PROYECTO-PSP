import java.net.Socket;

public class Conexion extends Thread {
    public Socket clientes;

    public Conexion(Socket clientes) {
        this.clientes = clientes;
    }

    @Override
    public void run() {
        
    }
}
