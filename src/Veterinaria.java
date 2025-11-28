import java.util.Scanner;

public class Veterinaria {

    public static void clasificarMascota(Scanner sc) {

        System.out.println("\n--- 2. Veterinaria ---");

        System.out.print("Tipo de animal (perro, gato, ave, otro): ");
        String tipoAnimal = sc.next().toLowerCase();

        System.out.print("Edad del animal: ");
        int edad = sc.nextInt();

        String veterinario;

        switch (tipoAnimal) {
            case "perro":
                veterinario = "veterinario canino";
                break;
            case "gato":
                veterinario = "veterinario felino";
                break;
            case "ave":
                veterinario = "veterinario de animales exóticos";
                break;
            default:
                veterinario = "veterinario general";
        }

        boolean requiereVacuna =
                (tipoAnimal.equals("perro") || tipoAnimal.equals("gato")) &&
                        edad > 5;

        System.out.println("Veterinario asignado: " + veterinario);

        if (requiereVacuna) {
            System.out.println("Recomendación: se recomienda vacunación adicional.");
        }
    }
}
