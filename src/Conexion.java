import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Conexion extends Thread {
    public Socket clientes;

    public Conexion(Socket clientes) {
        this.clientes = clientes;
    }

    @Override
    public void run() {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(clientes.getInputStream()));
            PrintWriter salida = new PrintWriter(clientes.getOutputStream(), true);

            boolean existe = false;
            String operacion = "";

            while (true) {
                String recepcion = entrada.readLine();
                if (recepcion == null) {
                    break;
                }

                int n1 = 0;
                int n2 = 0;
                int suma = 0;

                if (!existe) {
                    String[] separacion = recepcion.trim().split("\\s+");
                    if (separacion[0].equalsIgnoreCase("SUMA")) {
                        if (separacion.length == 3) {
                            try {
                                operacion = separacion[0].trim();

                                n1 = Integer.parseInt(separacion[1]);
                                n2 = Integer.parseInt(separacion[2]);

                                suma = n1 + n2;

                                existe = true;
                                salida.println(operacion + "    " + suma);

                            } catch (Exception i) {
                                System.out.println(i.getMessage());
                            }

                        } else {
                            salida.println("Formato invalido");
                        }
                    } else {
                        salida.println("Introduce un operador valido");
                    }

                    continue;
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
