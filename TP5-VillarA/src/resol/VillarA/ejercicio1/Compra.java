package resol.VillarA.ejercicio1;

public class Compra {
    private Prenda prenda;
    private MetodoPago metodoPago;
    private boolean aplicoCupon;

    public Compra(Prenda prenda, MetodoPago metodoPago, boolean aplicoCupon) {
        this.prenda = prenda;
        this.metodoPago = metodoPago;
        this.aplicoCupon = aplicoCupon;
    }

    public void mostrarDetalle() {
        System.out.println("- Prenda elegida: " + prenda.getTipo() + " (Talle: " + prenda.getTalle() + ")");
        System.out.println("- Precio base: $" + prenda.getPrecioBase());
        metodoPago.procesarPago(prenda.getPrecioBase(), aplicoCupon);
        System.out.println("----------------------------");
    }
}
