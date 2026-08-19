import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        do{

            System.out.print("Digite uma senha: ");
            String senha = sc.nextLine();

            int quantidadeLetraMaiscula = 0;
            int quantidadeNumero = 0;

            for (int cont = 0; cont < senha.length() ; cont++){
                char letra = senha.charAt(cont);

                if (Character.isDigit(letra)){
                    quantidadeNumero++;
                }
                if (Character.isUpperCase(letra)){
                    quantidadeLetraMaiscula ++;
                }
            }

            if (senha.length() < 8){
                System.out.println("A senha deve ter no mínimo 8 caracteres.");
            }
            if (quantidadeNumero < 1){
                System.out.println("A senha deve conter pelo menos 1 número.");
            }
            if (quantidadeLetraMaiscula < 1){
                System.out.println("A senha deve conter pelo menos 1 letra maiúscula.");
            }

            if (senha.length() >= 8 && quantidadeNumero >= 1 && quantidadeLetraMaiscula >=1 ){
                System.out.println("Senha cadastrada com sucesso!");
                break;
            }

        }while (true);

    }
}
