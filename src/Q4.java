import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu peso: ");
        double peso = sc.nextDouble();
        System.out.print("Digite sua altura : ");
        double altura = sc.nextDouble();

        double imc= peso / ( altura * altura);

        String classificacaoImc;

        if ( imc < 18.5 ){
            classificacaoImc = "Abaixo do peso";
        }
        else if (imc < 25) {
            classificacaoImc = "Peso normal";
        }
        else if (imc < 30) {
            classificacaoImc = "Sobrepeso";
        }
        else{
            classificacaoImc = "Obeso";
        }

        System.out.print("Você está : "+ classificacaoImc);
    }
}
