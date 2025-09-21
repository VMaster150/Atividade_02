import java.util.Scanner;

public class Q_16 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o consumo em kWh:");
        double consumo = scanner.nextDouble();

        System.out.println("Digite o tipo de instalação (R - Residencial, C - Comercial, I - Industrial):");
        char tipoInstalacao = scanner.next().toUpperCase().charAt(0);

        double valorConta = 0;

        switch (tipoInstalacao) {
            case 'R':
                if (consumo <= 500) {
                    valorConta = consumo * 0.70;
                } else {
                    valorConta = consumo * 0.85;
                }
                break;
            case 'C':
                if (consumo <= 1000) {
                    valorConta = consumo * 1.00;
                } else {
                    valorConta = consumo * 1.20;
                }
                break;
            case 'I':
                if (consumo <= 5000) {
                    valorConta = consumo * 1.50;
                } else {
                    valorConta = consumo * 2.00;
                }
                break;
            default:
                System.out.println("Tipo de instalação inválido.");
                break;
        }

        if (valorConta > 0) {
            System.out.printf("O valor total da conta de energia é: R$ %.2f\n", valorConta);
        }

        scanner.close();
    }
}