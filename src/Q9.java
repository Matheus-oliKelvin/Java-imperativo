import java.util.Scanner;

public class Q9 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         double maiorPeso = 0;
         double menorPeso = 999999;
         int contadorCadastros = 0;

        while (true){

            System.out.println("--- MENU ---");
            System.out.println("1- Cadastrar Peso");
            System.out.println("2- Finalizar Sistema");

            int opcaoMenu = sc.nextInt();


            if (opcaoMenu == 1){
                System.out.print("Digite o peso do animal: ");
                double pesoAnimal = sc.nextDouble();

                if (pesoAnimal > maiorPeso) {
                    maiorPeso = pesoAnimal;
                }
                if (pesoAnimal < menorPeso) {
                    menorPeso = pesoAnimal;
                }

                contadorCadastros++;

            }
            else if (opcaoMenu == 2){
                System.out.println("Quantidade de animais registrados: "+ contadorCadastros);
                System.out.println("Maior peso registrado: "+ maiorPeso);
                System.out.println("Menor peso registrado: "+ menorPeso);

                System.out.println("Encerrando o sistema...");
                break;
            }

        }
    }
}
