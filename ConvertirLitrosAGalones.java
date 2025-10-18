import java.util.Scanner;

public class ConvertirLitrosAGalones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la cantidad en litros: ");
        double litros = scanner.nextDouble();

        double galones = litros / 3.78541;

        System.out.printf("%.2f litros equivalen a %.2f galones.%n", litros, galones);
    }
}