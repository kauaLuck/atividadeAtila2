import java.util.Scanner;

public class black_friday{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------------------------------------------");
        System.out.println("Código  | Condição de Pagamento   | Descontos (%)");
        System.out.println("-----------------------------------------------");
        System.out.println("1       | À vista (em espécie)    | 10% ");
        System.out.println("2       | Cartão de debito        | 5%");
        System.out.println("3       | Cartão de crédito       | 3%");
        System.out.println("4       | PIX                     | 7.5%");
        System.out.println("-----------------------------------------------");

        System.out.print("Digite o valor da venda: R$ ");
        double valor = sc.nextDouble();

        System.out.println("Forma de pagamento:");
        System.out.println("1 - À vista (10%)");
        System.out.println("2 - Débito (5%)");
        System.out.println("3 - Crédito (3%)");
        System.out.println("4 - PIX (7.5%)");
        System.out.print("Escolha a opção: ");

        int opcao = sc.nextInt();

        double desconto = 0;

        if (opcao == 1) {
            desconto = 0.10;
        } else if (opcao == 2) {
            desconto = 0.05;
        } else if (opcao == 3) {
            desconto = 0.03;
        } else if (opcao == 4) {
            desconto = 0.075;
        } else {
            System.out.println("Opção inválida!");
            sc.close();
            return;
        }

        double valorFinal = valor - (valor * desconto);

        System.out.println("Valor final a pagar: R$ " + valorFinal);


    }
}