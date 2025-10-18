import java.util.Scanner;

public class ConvertirCmAPulgadas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la cantidad en centímetros: ");
        double centimetros = scanner.nextDouble();

        double pulgadas = centimetros / 2.54;

        System.out.printf("%.2f cm equivalen a %.2f pulgadas.%n", centimetros, pulgadas);
    }
}