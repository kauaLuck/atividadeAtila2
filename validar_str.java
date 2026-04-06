import java.util.Scanner;

public class validar_str{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um texto:");
        String texto =  sc.nextLine();

        if (texto.trim().isEmpty()){
            System.out.print("Dado inválido!");
        }else{
            System.out.print("Você digitou:"+ texto);
        }
    }
}