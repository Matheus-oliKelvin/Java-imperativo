import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tipo de combustivel ( G- gasolina   A- álcool ): " );
        char tipoCombustivel = sc.next().charAt(0);

        System.out.print("Digite a quantidade de combustivel em litros: ");
        double quantidadeCombustivel = sc.nextDouble();

        double valorTotal = 0;
        if (tipoCombustivel == 'G' || tipoCombustivel == 'g'){
            valorTotal = 5.50 * quantidadeCombustivel;
        }
        else if (tipoCombustivel == 'A' || tipoCombustivel == 'a'){
            valorTotal = 4.0 * quantidadeCombustivel;
        }

        System.out.println("O valor total é : " + valorTotal);
    }
}
