import java.util.Scanner;

public class Q_17 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número inteiro:");
        int n1 = scanner.nextInt();

        System.out.println("Digite o segundo número inteiro:");
        int n2 = scanner.nextInt();

        System.out.println("Digite o terceiro número inteiro:");
        int n3 = scanner.nextInt();

        System.out.println("Os números em ordem crescente são:");

        if (n1 <= n2 && n1 <= n3) {
            System.out.print(n1 + ", ");
            if (n2 <= n3) {
                System.out.println(n2 + ", " + n3);
            } else {
                System.out.println(n3 + ", " + n2);
            }
        } else if (n2 <= n1 && n2 <= n3) {
            System.out.print(n2 + ", ");
            if (n1 <= n3) {
                System.out.println(n1 + ", " + n3);
            } else {
                System.out.println(n3 + ", " + n1);
            }
        } else {
            System.out.print(n3 + ", ");
            if (n1 <= n2) {
                System.out.println(n1 + ", " + n2);
            } else {
                System.out.println(n2 + ", " + n1);
            }
        }

        scanner.close();
    }
}