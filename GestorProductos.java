/**
 * Clase GestorProductos
 * Administra el arreglo de productos existentes: registrar, visualizar y buscar.
 * Se compone de objetos Producto (relacion de composicion del diagrama).
 */
public class GestorProductos {

    public static final int CAPACIDAD = 10;

    private Producto[] productosExistentes;
    private Producto producto;
    private int total;

    public GestorProductos() {
        this.productosExistentes = new Producto[CAPACIDAD];
        this.producto = null;
        this.total = 0;
    }

    // ----- Registrar un producto nuevo en el arreglo -----
    public void registrarProducto() {
        if (total == CAPACIDAD) {
            System.out.println("No se pudo registrar: el arreglo esta lleno (" + CAPACIDAD + " productos).");
            return;
        }

        String nombre = Principal.leerTexto("Nombre del producto: ");
        int id = Principal.leerEntero("ID del producto (numero entero positivo): ");

        if (id <= 0) {
            System.out.println("No se pudo registrar: el ID debe ser mayor que cero.");
            return;
        }
        if (existeId(id)) {
            System.out.println("No se pudo registrar: ya existe un producto con el ID " + id + ".");
            return;
        }

        producto = new Producto(nombre, id);
        productosExistentes[total] = producto;
        total++;
        System.out.println("Producto registrado correctamente: " + producto);
    }

    // ----- Visualizar todos los productos registrados -----
    public void visualizarProductos() {
        if (total == 0) {
            System.out.println("Aun no hay productos registrados.");
            return;
        }
        System.out.println("\n--- Productos registrados (" + total + ") ---");
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + productosExistentes[i]);
        }
    }

    // ----- Buscar un producto por su ID -----
    public void buscarProductos(int idProducto) {
        if (total == 0) {
            System.out.println("Aun no hay productos registrados.");
            return;
        }
        for (int i = 0; i < total; i++) {
            if (productosExistentes[i].getId() == idProducto) {
                producto = productosExistentes[i];
                System.out.println("Producto encontrado: " + producto);
                return;
            }
        }
        System.out.println("No se encontro ningun producto con el ID " + idProducto + ".");
    }

    private boolean existeId(int id) {
        for (int i = 0; i < total; i++) {
            if (productosExistentes[i].getId() == id) {
                return true;
            }
        }
        return false;
    }
}
