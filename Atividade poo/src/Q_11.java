import java.util.Scanner;

public class Q_11 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o salário atual do funcionário:");
        double salario = scanner.nextDouble();

        System.out.println("Digite os anos de serviço do funcionário:");
        int anosDeServico = scanner.nextInt();

        double bonusPorcentagem;

        if (anosDeServico > 5) {
            bonusPorcentagem = 0.20;
        } else if (anosDeServico >= 3) {
            bonusPorcentagem = 0.15;
        } else {
            bonusPorcentagem = 0.10;
        }

        double valorBonus = salario * bonusPorcentagem;

        double novoSalario = salario + valorBonus;

        System.out.printf("Salário atual: R$ %.2f\n", salario);
        System.out.printf("Anos de serviço: %d\n", anosDeServico);
        System.out.printf("Valor do bônus: R$ %.2f\n", valorBonus);
        System.out.printf("Novo salário (com bônus): R$ %.2f\n", novoSalario);

        scanner.close();
    }
}