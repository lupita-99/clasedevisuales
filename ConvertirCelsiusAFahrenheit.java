import java.util.Scanner;

public class ConvertirCelsiusAFahrenheit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la temperatura en grados Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.printf("%.2f °C equivalen a %.2f °F.%n", celsius, fahrenheit);
    }
}
