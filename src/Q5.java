import java.util.Scanner;

public class Q5 {
    public static void main(String[] args ) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome de usuário: ");
        String usuario = sc.nextLine();
        System.out.print("Digite sua senha: ");
        String senha = sc.nextLine();


        if (usuario.equals("admin") && senha.equals("1234")){
            System.out.println("Login bem-sucedido");
        }
        else{
            System.out.println("Usuário ou senha incorretos");
        }

    }
}
