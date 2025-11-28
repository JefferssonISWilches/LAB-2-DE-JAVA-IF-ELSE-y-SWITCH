import java.util.Scanner;

public class TiendaRopa {

    public static void calcularCompra(Scanner sc) {

        System.out.println("\n--- 4. Tienda de ropa ---");

        System.out.print("Tipo de prenda (camisa, pantalon, chaqueta): ");
        String prenda = sc.next().toLowerCase();

        System.out.print("Cantidad a comprar: ");
        int cantidad = sc.nextInt();

        double precioBase;

        switch (prenda) {
            case "camisa":
                precioBase = 30000;
                break;
            case "pantalon":
                precioBase = 50000;
                break;
            case "chaqueta":
                precioBase = 80000;
                break;
            default:
                System.out.println("Prenda no valida");
                return;
        }

        double total = precioBase * cantidad;

        if (cantidad > 5) total *= 0.85;

        System.out.println("Total final a pagar: $" + total);
    }
}
