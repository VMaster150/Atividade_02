import java.util.Scanner;

public class Q_03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número:");
        double numero = scanner.nextDouble();

        if (numero == 0) {
            System.out.println("Zero");
        } else {
            if (numero > 0) {
                System.out.println("Positivo");
            } else {
                System.out.println("Negativo");
            }

            if (numero % 2 == 0) {
                System.out.println("Par");
            } else {
                System.out.println("Ímpar");
            }
        }
        scanner.close();
    }
}