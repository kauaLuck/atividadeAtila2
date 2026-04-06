import java.util.Scanner;

public class multa {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a velocidade:");
        int velocidade = sc.nextInt();

        if (velocidade <= 80) {
            System.out.println("Sem multa!");} else{
            int excesso = velocidade - 80;
            int multa = excesso * 50;

            System.out.print("Você foi multado!");
            System.out.print("Passou do limite " + excesso +"km/h");
            System.out.print("Valor da multa: R$"+ multa);
        }
    }
}