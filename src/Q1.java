import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        // a)
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        // b)
        System.out.print("Olá, " + nome + "!" + " Você tem "+ idade + " anos.");



    }

}