import java.util.Scanner;

public class SistemaFacturacion {

    public static void procesarFactura(Scanner sc) {

        System.out.println("\n--- 1. Sistema de facturacion ---");

        System.out.print("Ingresa el valor total de la compra: ");
        double valorCompra = sc.nextDouble();

        System.out.print("Cuantos productos compraste?: ");
        int cantidadProductos = sc.nextInt();

        System.out.print("Tiene membresia? (si/no): ");
        String respuestaMembresia = sc.nextLine().toLowerCase();

        boolean tieneMembresia = respuestaMembresia.equals("si");

        double descuento = 0;

        if (tieneMembresia) descuento += 0.10;
        if (cantidadProductos > 10) descuento += 0.05;

        double totalFinal = valorCompra - (valorCompra * descuento);

        System.out.println("Total final a pagar: $" + totalFinal);
    }
}
