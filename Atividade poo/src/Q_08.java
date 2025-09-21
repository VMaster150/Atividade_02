import java.util.Scanner;


public class Q_08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double n1 = input.nextDouble();
        System.out.println("Digite o início: ");
        double n2 = input.nextDouble();
        System.out.println("Digite o fim: ");
        double n3 = input.nextDouble();
        if (n1 >= n2 && n1 <= n3){
            System.out.println("Dentro do intervalo");
        }
        else{
            System.out.println("Fora do intervalo");
        }


    }
}