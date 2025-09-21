import java.util.Scanner;

public class Q_13 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o peso da encomenda em kg:");
        double peso = scanner.nextDouble();

        System.out.println("Digite a distância em km:");
        double distancia = scanner.nextDouble();

        double taxaFixa;
        double taxaPorKm;

        if (peso <= 1) {
            taxaFixa = 10.00;
            taxaPorKm = 0.50;
        } else if (peso > 1 && peso <= 5) {
            taxaFixa = 15.00;
            taxaPorKm = 0.80;
        } else {
            taxaFixa = 20.00;
            taxaPorKm = 1.00;
        }

        double valorTotalFrete = taxaFixa + (distancia * taxaPorKm);

        System.out.printf("O valor total do frete é: R$ %.2f\n", valorTotalFrete);

        scanner.close();
    }
}