import java.util.Scanner;

public class Q_12 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número inteiro positivo:");
        int numero = scanner.nextInt();

        if (numero <= 1) {
            System.out.println("Não é primo");
        } else {
            boolean Primo = true;
            //
            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    Primo = false;
                    break;
                }
            }

            if (Primo) {
                System.out.println("É primo");
            } else {
                System.out.println("Não é primo");
            }
        }

        scanner.close();
    }
}