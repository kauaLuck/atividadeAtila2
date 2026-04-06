import java.util.Scanner;

public class validar_int {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um valor inteiro:");
        String inteiro = sc.nextLine();

        if (inteiro.trim().isEmpty()) {
            System.out.println("Dado inválido");
        } else {
            int numero = Integer.parseInt(inteiro);
            System.out.println("Você digitou: " + numero);
        }
    }
}