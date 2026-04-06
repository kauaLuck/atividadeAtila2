import java.util.Scanner;

public class dois_logins {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o usuário:");
        String usu1 = sc.nextLine();

        System.out.print("Digite a senha:");
        String sen1 = sc.nextLine();

        if ((usu1.equals("atila") && sen1.equals("12345")) ||
                (usu1.equals("olivi") && sen1.equals("54321"))) {

            System.out.println("Seja bem vindo!");

        } else {
            System.out.println("Usuário ou senha não inválido!");
        }


    }
}