import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora: ");
        double ganhoPorHora = sc.nextDouble();
        System.out.print("Quantas horas você trabalhou esse mês: ");
        int horasTrabalhadaMensalmente = sc.nextInt();

        double salarioBruto = ganhoPorHora * horasTrabalhadaMensalmente ;
        double descontoImpostoDeRenda = salarioBruto *  (11.0 /100);
        double descontoInss = salarioBruto *  (8.0/100);
        double descontoSindicato = salarioBruto * (5.0/100);
        double descontosTotais = descontoImpostoDeRenda + descontoInss  + descontoSindicato;
        double salarioLiquido = salarioBruto - descontosTotais;

        System.out.println("Seu salário bruto foi de: " + salarioBruto + "R$");
        System.out.println("O desconto para o imposto de renda foi de: " + descontoImpostoDeRenda + "R$");
        System.out.println("O desconto para o INSS foi de: " + descontoInss + "R$");
        System.out.println("O desconto para o Sindicato foi de: " + descontoSindicato + "R$");
        System.out.println("Seu salário líquido foi de: " + salarioLiquido + "R$");

    }
}
