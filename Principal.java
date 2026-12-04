import java.util.Scanner;

/**
 * Clase Principal
 * Contiene el metodo main y el menu de la aplicacion.
 */
public class Principal {

    private static Scanner entrada = new Scanner(System.in);
    private GestorProductos gestor;

    public Principal() {
        this.gestor = new GestorProductos();
    }

    public static void main(String[] args) {
        Principal app = new Principal();
        int opcion;
        do {
            System.out.println("\n===== GESTOR DE PRODUCTOS =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Visualizar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("0. Salir");
            opcion = leerEntero("Opcion: ");

            switch (opcion) {
                case 1:
                    app.gestor.registrarProducto();
                    break;
                case 2:
                    app.gestor.visualizarProductos();
                    break;
                case 3:
                    int id = leerEntero("ID del producto a buscar: ");
                    app.gestor.buscarProductos(id);
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion invalida. Intenta de nuevo.");
            }
        } while (opcion != 0);
        entrada.close();
    }

    // ----- Metodos auxiliares de lectura (usados tambien por GestorProductos) -----
    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }
    }

    public static String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = entrada.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El dato no puede quedar vacio.");
            }
        } while (texto.isEmpty());
        return texto;
    }
}
