package resol.VillarA.ejercicio1;

public class PagoContado implements MetodoPago {
    @Override
    public void procesarPago(double precioBase, boolean aplicaCupon) {
        double descuentoEfectivo = precioBase * 0.15;
        double subtotal = precioBase - descuentoEfectivo;
        double descuentoCupon = 0;

        if (aplicaCupon) {
            descuentoCupon = subtotal * 0.10;
        }

        double precioFinal = subtotal - descuentoCupon;

        System.out.println("- Método de pago elegido: Al Contado");
        System.out.println("- Descuento aplicado por pago en efectivo: -$" + descuentoEfectivo);
        if (aplicaCupon) {
            System.out.println("- Descuento aplicado por cupón válido: -$" + descuentoCupon);
        }
        System.out.println("- PRECIO FINAL A PAGAR: $" + precioFinal);
    }
}
