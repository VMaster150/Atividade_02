import java.util.Scanner;


public class Q_05 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número de 1 à 7: ");
        int n1 = input.nextInt();
        if (n1 == 1){
            System.out.print("Domingo");
        }
        else if (n1 == 2){
            System.out.print("Segunda");
        }
        else if (n1 == 3){
            System.out.print("Terça");
        }
        else if (n1 == 4){
            System.out.print("Quarta");
        }
        else if (n1 == 5){
            System.out.print("Quinta");
        }
        else if (n1 == 6){
            System.out.print("Sexta");
        }
        else if (n1 == 7){
            System.out.print("Sábado");
        }
        else if (n1 > 7){
            System.out.print("Número inválido");
        }
    }
}
