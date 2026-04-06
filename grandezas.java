import java.util.Scanner;

public class grandezas{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("------------------------------");
        System.out.println("CÁLCULO DE GRANDEZAS ELÉTRICAS");
        System.out.println("------------------------------");
        System.out.println("1. Tensão (em Volt)");
        System.out.println("2. Resistência (em Ohm)");
        System.out.println("3. Corrente (em Ampére)");
        System.out.println("4. Sair do programa");
        System.out.println("------------------------------");
        System.out.print("Qual grandeza deseja calcular?(digite o númemo conforme a tabela mostra as opções): ");

        int opcao = sc.nextInt();

        if (opcao == 1) {
            // TENSÃO
            System.out.print("Digite a resistência (Ohm): ");
            double R = sc.nextDouble();

            System.out.print("Digite a corrente (A): ");
            double I = sc.nextDouble();

            double U = R * I;

            System.out.println("Tensão (U) = " + U + " V");

        } else if (opcao == 2) {
            // RESISTÊNCIA
            System.out.print("Digite a tensão (V): ");
            double U = sc.nextDouble();

            System.out.print("Digite a corrente (A): ");
            double I = sc.nextDouble();

            double R = U / I;

            System.out.println("Resistência (R) = " + R + " Ohm");

        } else if (opcao == 3) {
            // CORRENTE
            System.out.print("Digite a tensão (V): ");
            double U = sc.nextDouble();

            System.out.print("Digite a resistência (Ohm): ");
            double R = sc.nextDouble();

            double I = U / R;

            System.out.println("Corrente (I) = " + I + " A");

        } else if (opcao == 4) {
            System.out.println("Encerrando o programa...");

        } else {
            System.out.println("Opção inválida!");
        }




    }
}