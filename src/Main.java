import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== Taller 5 Control Flow ===");

        SistemaFacturacion.procesarFactura(sc);
        Veterinaria.clasificarMascota(sc);
        Parqueadero.calcularParqueadero(sc);
        TiendaRopa.calcularCompra(sc);

        sc.close();
    }
}
