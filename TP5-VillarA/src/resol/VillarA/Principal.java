package resol.VillarA;
import java.util.Scanner;
import resol.VillarA.ejercicio1.Ejercicio1;
import resol.VillarA.ejercicio2.Ejercicio2;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL TP5 ===");
            System.out.println("1. Ejecutar Ejercicio 1 (Tienda de Ropa)");
            System.out.println("2. Ejecutar Ejercicio 2 (Agenda Telefónica)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    // Acá se llama al Ejercicio 1
                    Ejercicio1.ejecutar();
                    break;
                case 2:
                    // Acá se llama al Ejercicio 2
                    Ejercicio2.ejecutar();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intentá de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
