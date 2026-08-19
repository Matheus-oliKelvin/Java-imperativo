import java.util.Scanner;


public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("De qual número você deseja ver a tabuada ( de 1 a 10) :  ");
        int numeroTabuada = sc.nextInt();

        System.out.println("Tabuada de " + numeroTabuada + ":");

        for (int cont = 1 ; cont <= 10; cont++){
            int multiplicacaoTabuada = cont * numeroTabuada;
            System.out.println(numeroTabuada + " X " + cont + " = " + multiplicacaoTabuada);
        }
    }
}
