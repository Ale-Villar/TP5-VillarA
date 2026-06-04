package resol.VillarA.ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio1 {
    public static void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        List<Prenda> catalogo = new ArrayList<>();
        List<Compra> historialCompras = new ArrayList<>();

        catalogo.add(new Prenda("Camisa", 25000, "M"));
        catalogo.add(new Prenda("Pantalón", 45000, "42"));
        catalogo.add(new Prenda("Zapatillas", 80000, "41"));

        int opcion;
        do {
            System.out.println("\n=== TIENDA DE ROPA ===");
            System.out.println("1. Visualizar catálogo");
            System.out.println("2. Realizar una compra");
            System.out.println("3. Listar historial de compras realizadas");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- CATÁLOGO ---");
                    for (int i = 0; i < catalogo.size(); i++) {
                        System.out.println((i + 1) + ". " + catalogo.get(i).toString());
                    }
                    break;
                case 2:
                    System.out.print("\nSeleccione el número de la prenda a comprar (1-" + catalogo.size() + "): ");
                    int opcionPrenda = scanner.nextInt() - 1;
                    
                    if (opcionPrenda >= 0 && opcionPrenda < catalogo.size()) {
                        Prenda prendaSeleccionada = catalogo.get(opcionPrenda);

                        System.out.print("¿Tiene un cupón de descuento válido? (true/false): ");
                        boolean tieneCupon = scanner.nextBoolean();

                        System.out.println("Método de pago:");
                        System.out.println("1. Al contado (15% descuento)");
                        System.out.println("2. En cuotas (recargo del 5%, 8% o 12%)");
                        System.out.print("Seleccione (1 o 2): ");
                        int opcionPago = scanner.nextInt();

                        MetodoPago pago;
                        if (opcionPago == 1) {
                            pago = new PagoContado();
                        } else {
                            System.out.print("Ingrese la cantidad de cuotas: ");
                            int cuotas = scanner.nextInt();
                            pago = new PagoCuotas(cuotas);
                        }

                        Compra nuevaCompra = new Compra(prendaSeleccionada, pago, tieneCupon);
                        System.out.println("\n--- TICKET DE COMPRA ---");
                        nuevaCompra.mostrarDetalle();
                        
                        historialCompras.add(nuevaCompra);
                    } else {
                        System.out.println("Opción de prenda inválida.");
                    }
                    break;
                case 3:
                    System.out.println("\n--- HISTORIAL DE COMPRAS ---");
                    if (historialCompras.isEmpty()) {
                        System.out.println("Aún no se han realizado compras.");
                    } else {
                        for (int i = 0; i < historialCompras.size(); i++) {
                            System.out.println("\nCompra #" + (i + 1) + ":");
                            historialCompras.get(i).mostrarDetalle();
                        }
                    }
                    break;
                case 0:
                    System.out.println("Cerrando la tienda...");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }
        } while (opcion != 0);
    }
}
