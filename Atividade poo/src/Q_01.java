import java.util.Scanner;


public class Q_01 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = input.nextInt();
        if (idade >= 0 && idade <= 17) {
            System.out.println("Você é menor de idade");
        }
        else if (idade >= 18 && idade <= 100) {
            System.out.println("Você é maior de idade");
        }
    }
}
