import java.util.Scanner;

public class ConvertirKmAMetros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la cantidad en kilómetros: ");
        double kilometros = scanner.nextDouble();

        double metros = kilometros * 1000;

        System.out.printf("%.2f km equivalen a %.2f metros.%n", kilometros, metros);
    }
}