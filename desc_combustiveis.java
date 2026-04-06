import java.util.Scanner;

public class desc_combustiveis {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira letra do combustível (A -Álcool / G -Gasolina):");
        String tipo = sc.nextLine();

        System.out.print("Digite a quantidade de litros:");
        double litros = sc.nextDouble();

        double precoLitro = 0;
        double desconto = 0;

        if (tipo.equals("A")) {
            precoLitro = 2.89;

            if (litros <= 20) {
                desconto = 0.03;
            } else {
                desconto = 0.05;
            }

        } else if (tipo.equals("G")) {
            precoLitro = 4.95;

            if (litros <= 20) {
                desconto = 0.04;
            } else {
                desconto = 0.06;
            }

        } else {
            System.out.print("Tipo de combustível inválido!");
            return;
        }

        double total = litros * precoLitro;
        double valorFinal = total - (total * desconto);

        System.out.println("Valor a pagar: R$ " + valorFinal);

    }
}