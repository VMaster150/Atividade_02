import java.util.Scanner;

public class Q_14 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a idade do atleta:");
        int idade = scanner.nextInt();

        if (idade < 5) {
            System.out.println("Idade inválida para a classificação. A idade mínima é 5 anos.");
        } else if (idade <= 12) {
            System.out.println("Categoria: Infantil");
        } else if (idade <= 17) {
            System.out.println("Categoria: Juvenil");
        } else if (idade <= 40) {
            System.out.println("Categoria: Adulto");
        } else {
            System.out.println("Categoria: Master");
        }

        scanner.close();
    }
}