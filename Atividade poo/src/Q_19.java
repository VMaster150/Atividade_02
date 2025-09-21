import java.util.Scanner;

public class Q_19 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número de 3 dígitos:");
        int numero = scanner.nextInt();

        if (numero >= 100 && numero <= 999) {
            int primeiroDigito = numero / 100;

            int ultimoDigito = numero % 10;

            if (primeiroDigito == ultimoDigito) {
                System.out.println("É palíndromo");
            } else {
                System.out.println("Não é palíndromo");
            }
        } else {
            System.out.println("O número digitado não tem 3 dígitos.");
        }

        scanner.close();
    }
}