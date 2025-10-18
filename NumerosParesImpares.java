public class NumerosParesImpares {
    public static void main(String[] args) {
        int numero = 1;
        int paresEncontrados = 0;
        int imparesEncontrados = 0;

        System.out.println("Primeros 10 números pares:");
        while (paresEncontrados < 10) {
            if (numero % 2 == 0) {
                System.out.println(numero);
                paresEncontrados++;
            }
            numero++;
        }

        // Reiniciamos el contador para buscar impares
        numero = 1;

        System.out.println("\nPrimeros 10 números impares:");
        while (imparesEncontrados < 10) {
            if (numero % 2 != 0) {
                System.out.println(numero);
                imparesEncontrados++;
            }
            numero++;
        }
    }
}