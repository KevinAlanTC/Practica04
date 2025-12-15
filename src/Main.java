import modulos.*;
import interfaces.*;
/**
 * Clase para probar la implementación de arreglosInterface
 */
public class Main {

    public static void main(String[] args) {
        // Crear instancia de la implementación
        ManejadorLista manejo = new ManejadorLista();
        //Crear Administrador
        Administrador admin = new Administrador("Admins","Boss@gmail.com");
        // Crear arreglo de prueba
        Empleado[] empleados = {
            new Empleado("Juan Pérez", "corrego1@gmail.com"),
            new Empleado("María García", "corrego2@gmail.com"),
            new Empleado("Carlos López", "corrego3@gmail.com")
        };
        admin.mostrarMenu();
        empleados[0].mostrarMenu();

        System.out.println("=== PRUEBA DE IMPLEMENTACIÓN ARREGLOS INTERFACE ===\n");

        // 1. Mostrar arreglo original
        System.out.println("1. ARREGLO ORIGINAL:");
        imprimirArreglo(empleados);

        // 2. Probar regresarReversa
        System.out.println("\n2. ARREGLO EN REVERSA:");
        Empleado[] reversa = manejo.regresarReversa(empleados);
        imprimirArreglo(reversa);

        // 3. Probar agregarElemento
        System.out.println("\n3. AGREGAR ELEMENTO:");
        Empleado nuevoEmpleado = new Empleado("Ana Martínez", "correo90@gmail.com");
        Empleado[] conNuevo = manejo.agregarElemento(empleados, nuevoEmpleado);
        System.out.println("Después de agregar: " + nuevoEmpleado);
        imprimirArreglo(conNuevo);

        // 4. Probar buscarElemento
        System.out.println("\n4. BUSCAR ELEMENTO:");
        int posicionBuscar = 1;
        Empleado encontrado = manejo.buscarElemento(empleados, posicionBuscar);
        System.out.println("Empleado en posición " + posicionBuscar + ": " + encontrado);

        // 5. Probar eliminarElemento
        System.out.println("\n5. ELIMINAR ELEMENTO:");
        int posicionEliminar = 0;
        Empleado[] sinElemento = manejo.eliminarElemento(empleados, posicionEliminar);
        System.out.println("Después de eliminar posición " + posicionEliminar + ":");
        imprimirArreglo(sinElemento);


        try {
            manejo.regresarReversa(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        try {
            manejo.buscarElemento(empleados, 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

    }

    /**
     * Método auxiliar para imprimir arreglos
     */
    private static void imprimirArreglo(Empleado[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            System.out.println("Arreglo vacío o nulo");
            return;
        }

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("  [" + i + "] " + arreglo[i]);
        }
        System.out.println("  Total elementos: " + arreglo.length);
    }

    // Probar excepciones

}