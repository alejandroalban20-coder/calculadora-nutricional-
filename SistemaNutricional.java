import java.util.Scanner;

public class SistemaNutricional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char respuesta;

        do {
            double totalKcal = 0;
            char agregarOtro;

            do {
                System.out.print("\nIngrese la cantidad en gramos: ");
                double gramos = sc.nextDouble();

                System.out.print("Grupo (1:Proteína, 2:Grasa, 3:Carbohidrato): ");
                int grupo = sc.nextInt();

                if (grupo == 1) totalKcal += gramos * 4;
                else if (grupo == 2) totalKcal += gramos * 9;
                else if (grupo == 3) totalKcal += gramos * 4;
                else System.out.println("Grupo no válido.");

                System.out.print("¿Desea agregar otro ingrediente? (s/n): ");
                agregarOtro = sc.next().toLowerCase().charAt(0);

            } while (agregarOtro == 's');

            System.out.println("\n--- RESULTADO FINAL ---");
            System.out.println("Total acumulado: " + totalKcal + " kcal");

            if (totalKcal >= 500 && totalKcal <= 1200) {
                System.out.println("Estado: Valor nutricional ACEPTABLE.");
            } else {
                System.out.println("Estado: Valor nutricional NO ACEPTABLE.");
            }

            System.out.print("\n¿Desea volver a empezar de cero? (s/n): ");
            respuesta = sc.next().toLowerCase().charAt(0);

        } while (respuesta == 's');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}