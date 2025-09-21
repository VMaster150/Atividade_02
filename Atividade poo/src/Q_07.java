import java.util.Scanner;


public class Q_07 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

         System.out.println("Digite o valor: ");
         double precoInicial = input.nextDouble();

         System.out.println("Escolha a forma de pagamento");
         System.out.println("[1] - À vista");
         System.out.println("[2] - À prazo");

         int opcao = input.nextInt();
         if(opcao == 1){
             double soma  =  precoInicial * 0.90;
             System.out.println(soma);
             System.out.println("O valor da pagamento foi: R$ "+soma);
         }
         else if(opcao == 2){
             double soma  =  precoInicial * 1.05;
             System.out.println(soma);
             System.out.println("O valor da pagamento foi: R$ "+soma);
         }
    }
}
