import java.util.Scanner;

public class maior_menor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número:");
        int n1 = sc.nextInt();
        System.out.print("Digite o segundo número:");
        int n2 = sc.nextInt();
        System.out.print("Digite o terceiro número:");
        int n3 = sc.nextInt();

        int maior = n1;
        int menor = n1;

        // Descobrir o maior
        if (n2 > maior) {
            maior = n2;
        }
        if (n3 > maior) {
            maior = n3;
        }

        // Descobrir o menor
        if (n2 < menor) {
            menor = n2;
        }
        if (n3 < menor) {
            menor = n3;
        }

        int soma = n1 + n2 + n3;
        int media = soma / 3;


        System.out.println("Maior = " + maior);
        System.out.println("Menor = " + menor);
        System.out.println("Soma = " + soma);
        System.out.println("Média = " + media);
    }
}