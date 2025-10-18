import java.util.Scanner;

public class Cuadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la longitud del lado del cuadrado: ");
        double lado = scanner.nextDouble();

        double perimetro = lado * 4;
        double area = lado * lado;

        System.out.printf("Perímetro: %.2f unidades%n", perimetro);
        System.out.printf("Área: %.2f unidades cuadradas%n", area);
    }
}
