import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numeroInteiro = sc.nextInt();

        if (numeroInteiro % 2 == 0){
            System.out.println("O número "+ numeroInteiro + " é par");
        }
        else{
            System.out.println("O número "+ numeroInteiro + " é ímpar");
        }


    }
}
