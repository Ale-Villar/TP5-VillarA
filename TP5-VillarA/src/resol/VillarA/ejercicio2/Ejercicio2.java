package resol.VillarA.ejercicio2;
import java.util.Scanner;

public class Ejercicio2 {
    public static void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        Agenda agenda = new Agenda(); // Se inicializa con el límite por defecto de 10
        int opcion;

        do {
            System.out.println("\n=== AGENDA TELEFÓNICA ===");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Buscar contacto por nombre");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Ver estado de la agenda");
            System.out.println("0. Volver al menú principal");
            System.out.print("Elija una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer del scanner

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese teléfono: ");
                    String telefono = scanner.nextLine();
                    agenda.agregarContacto(new Contacto(nombre, telefono));
                    break;
                case 2:
                    agenda.listarContactos();
                    break;
                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String nombreBusqueda = scanner.nextLine();
                    agenda.buscaContacto(nombreBusqueda);
                    break;
                case 4:
                    System.out.print("Ingrese el teléfono del contacto a eliminar: ");
                    String telEliminar = scanner.nextLine();
                    agenda.eliminarContacto(new Contacto("", telEliminar));
                    break;
                case 5:
                    System.out.println("Espacio libre: " + agenda.espacioLibre() + " lugares.");
                    if (agenda.agendaLlena()) {
                        System.out.println("¡Atención! La agenda está completamente llena.");
                    }
                    break;
                case 0:
                    System.out.println("Cerrando la agenda...");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }
        } while (opcion != 0);
    }
}
