import java.util.Scanner;

public class Q_15 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um ano para verificar se é bissexto:");
        int ano = scanner.nextInt();

        boolean ehBissexto;

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            ehBissexto = true;
        } else {
            ehBissexto = false;
        }

        if (ehBissexto) {
            System.out.println(ano + " é um ano bissexto.");
        } else {
            System.out.println(ano + " não é um ano bissexto.");
        }

        scanner.close();
    }
}