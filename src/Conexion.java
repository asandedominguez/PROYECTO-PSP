import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Conexion extends Thread {
    private final Socket clientes;

    public Conexion(Socket clientes) {
        this.clientes = clientes;
    }

    @Override
    public void run() {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(clientes.getInputStream()));
            PrintWriter salida = new PrintWriter(clientes.getOutputStream(), true);

            while (true) {
                String recepcion = entrada.readLine();
                if (recepcion == null) {
                    break;
                }

                int n1 = 0;
                int n2 = 0;

                String[] separacion = recepcion.trim().split("\\s+");
                String operacion = separacion[0];

                if (operacion.equalsIgnoreCase("ADIOS")) {
                    salida.println("¡Hasta la proxima!");
                    break;
                }

                if (operacion.equalsIgnoreCase("SUMA") || operacion.equalsIgnoreCase("RESTA") || operacion.equalsIgnoreCase("MULT") || operacion.equalsIgnoreCase("DIV")) {
                    if (separacion.length == 3) {
                        try {
                            n1 = Integer.parseInt(separacion[1]);
                            n2 = Integer.parseInt(separacion[2]);
                            int resultado = 0;

                            if (operacion.equalsIgnoreCase("SUMA")){
                                resultado = n1 + n2;
                            }

                            else if (operacion.equalsIgnoreCase("RESTA")) {
                                resultado = n1-n2;
                            }

                            else if (operacion.equalsIgnoreCase("MULT")) {
                                resultado = n1 * n2;
                            }

                            else if (operacion.equalsIgnoreCase("DIV")) {
                                if (n2 == 0) {
                                    salida.println("No se puede dividir entre 0");
                                    continue;
                                }
                                resultado = n1 / n2;
                            }

                            salida.println(operacion + "    " + resultado);

                        } catch (Exception i) {
                            salida.println(i.getMessage());
                        }

                    } else {
                        salida.println("Formato invalido");
                    }
                }

                else {
                    salida.println("Operador invalido");
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
