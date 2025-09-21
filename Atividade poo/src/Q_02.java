import java.util.Scanner;

public class Q_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite sua 1° nota: ");
        int nota1 = input.nextInt();
        System.out.println("Digite sua 2° nota: ");
        int nota2 = input.nextInt();
        System.out.println("Digite sua 3° nota: ");
        int nota3 = input.nextInt();
        System.out.println("Digite sua 4° nota: ");
        int nota4 = input.nextInt();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        if (media >= 7) {
            System.out.print("Sua média é " +  media);
            System.out.println("Aprovado");
        }
        else if (media >= 5 && media < 7) {
            System.out.print("Sua média é " +  media);
            System.out.println("Recuperação");
        }
        else if (media < 5) {
            System.out.print("Sua média é " +  media);
            System.out.println("Reprovado");
        }
    }
}
