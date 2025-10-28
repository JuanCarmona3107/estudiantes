package Vista;

import Controlador.Estudiantecontrolador;
import Modelo.Estudiante;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String ARCHIVO = "estudiantes.txt";

    public static void main(String[] args) {
        Estudiantecontrolador controller = new Estudiantecontrolador(ARCHIVO);
        Scanner sc = new Scanner(System.in, "UTF-8");

        while (true) {
            mostrarMenu();
            String opcion = sc.nextLine().trim();
            switch (opcion) {
                case "1": agregar(controller, sc); break;
                case "2": listar(controller); break;
                case "3": actualizar(controller, sc); break;
                case "4": eliminar(controller, sc); break;
                case "5":
                    System.out.println("Saliendo del sistema... 👋");
                    sc.close();
                    return;
                default:
                    System.out.println("Opción no válida, intenta nuevamente.");
            }
            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("=== SISTEMA DE GESTIÓN DE ESTUDIANTES ===");
        System.out.println("1. Agregar estudiante");
        System.out.println("2. Mostrar estudiantes");
        System.out.println("3. Actualizar estudiante");
        System.out.println("4. Eliminar estudiante");
        System.out.println("5. Salir");
        System.out.print("Selecciona una opción: ");
    }

    private static void agregar(Estudiantecontrolador controller, Scanner sc) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = leerEntero(sc);
        System.out.print("Carrera: ");
        String carrera = sc.nextLine();
        System.out.print("Promedio: ");
        double promedio = leerDouble(sc);
        controller.agregar(new Estudiante(nombre, edad, carrera, promedio));
        System.out.println("✅ Estudiante agregado correctamente.");
    }

    private static void listar(Estudiantecontrolador controller) {
        List<Estudiante> lista = controller.listar();
        if (lista.isEmpty()) System.out.println("No hay estudiantes registrados.");
        else lista.forEach(System.out::println);
    }

    private static void actualizar(Estudiantecontrolador controller, Scanner sc) {
        System.out.print("Nombre del estudiante a actualizar: ");
        String nombreBuscado = sc.nextLine();
        System.out.println("Nuevos datos:");
        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Nueva edad: ");
        int edad = leerEntero(sc);
        System.out.print("Nueva carrera: ");
        String carrera = sc.nextLine();
        System.out.print("Nuevo promedio: ");
        double promedio = leerDouble(sc);
        boolean ok = controller.actualizar(nombreBuscado, new Estudiante(nombre, edad, carrera, promedio));
        System.out.println(ok ? "✅ Actualizado correctamente." : "⚠️ Estudiante no encontrado.");
    }

    private static void eliminar(Estudiantecontrolador controller, Scanner sc) {
        System.out.print("Nombre del estudiante a eliminar: ");
        String nombre = sc.nextLine();
        boolean ok = controller.eliminar(nombre);
        System.out.println(ok ? "✅ Eliminado correctamente." : "⚠️ Estudiante no encontrado.");
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Por favor, ingresa un número entero: "); }
        }
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Por favor, ingresa un número decimal (ej. 3.5): "); }
        }
    }
}
