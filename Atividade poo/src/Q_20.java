import java.util.Scanner;

public class Q_20 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor total da compra:");
        double valorCompra = scanner.nextDouble();

        double desconto = 0;

        if (valorCompra > 100.00 && valorCompra <= 500.00) {
            desconto = valorCompra * 0.10;
        } else if (valorCompra > 500.00) {
            desconto = valorCompra * 0.20;
        }

        double valorComDesconto = valorCompra - desconto;

        System.out.printf("Valor da compra: R$ %.2f\n", valorCompra);
        System.out.printf("Valor do desconto: R$ %.2f\n", desconto);
        System.out.printf("Valor total a pagar (com desconto): R$ %.2f\n", valorComDesconto);

        scanner.close();
    }
}