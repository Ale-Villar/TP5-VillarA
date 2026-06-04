package resol.VillarA.ejercicio1;

public class PagoCuotas implements MetodoPago {
    private int cantidadCuotas;

    public PagoCuotas(int cantidadCuotas) {
        this.cantidadCuotas = cantidadCuotas;
    }

    @Override
    public void procesarPago(double precioBase, boolean aplicaCupon) {
        double descuentoCupon = 0;
        double baseCalculo = precioBase;

        if (aplicaCupon) {
            descuentoCupon = precioBase * 0.10; 
            baseCalculo = precioBase - descuentoCupon;
        }

        double porcentajeRecargo = 0;
        if (cantidadCuotas > 12) {
            porcentajeRecargo = 0.12;
        } else if (cantidadCuotas > 6) {
            porcentajeRecargo = 0.08;
        } else if (cantidadCuotas > 3) {
            porcentajeRecargo = 0.05;
        }

        double recargo = baseCalculo * porcentajeRecargo;
        double precioFinal = baseCalculo + recargo;

        System.out.println("- Método de pago elegido: En Cuotas");
        System.out.println("- Cantidad de cuotas seleccionadas: " + cantidadCuotas);
        if (aplicaCupon) {
            System.out.println("- Descuento aplicado por cupón válido: -$" + descuentoCupon);
        }
        if (porcentajeRecargo > 0) {
            System.out.println("- Recargo aplicado por pago en cuotas: +$" + recargo);
        }
        System.out.println("- PRECIO FINAL A PAGAR: $" + precioFinal);
    }
}
