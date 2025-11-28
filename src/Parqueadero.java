import java.util.Scanner;

public class Parqueadero {

    public static void calcularParqueadero(Scanner sc) {

        System.out.println("\n--- 3. Parqueadero ---");

        System.out.print("Tipo de vehiculo (auto, moto, bicicleta): ");
        String vehiculo = sc.next().toLowerCase();

        System.out.print("Hora de llegada (0-23): ");
        int hora = sc.nextInt();

        double costo = 0;

        switch (vehiculo) {
            case "auto":
                costo = 5000;
                break;
            case "moto":
                costo = 3000;
                break;
            case "bicicleta":
                costo = 1000;
                break;
            default:
                System.out.println("Tipo de vehiculo no valido");
                return; // detener
        }

        if (hora > 20) costo *= 1.20;

        System.out.println("Costo total del parqueadero: $" + costo);
    }
}
