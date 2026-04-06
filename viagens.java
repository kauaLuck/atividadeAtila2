import java.util.Scanner;

public class viagens {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Qual a distância que você deseja percorrer em km: ");
        double km = sc.nextDouble();

        double preco;

        if (km <= 200) {
            preco = km * 0.50;
        } else {
            preco = km * 0.45;
        }

        System.out.println("Nessa distância você irá gastar: R$ " + preco);


    }
}
