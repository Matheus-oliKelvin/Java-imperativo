import java.util.Scanner;

public class Q3 {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.print("Informe o primeiro número: ");
         int numero1 = sc.nextInt();
         System.out.print("Informe o segundo número: ");
         int numero2 = sc.nextInt();
         System.out.print("Informe o terceiro número: ");
         int numero3 = sc.nextInt();

         if (numero1 > numero2 && numero1 > numero3) {
             System.out.println("O primeiro número é o maior!");
         }
         else if ( numero2 > numero3){
             System.out.println("O segundo número é o maior!");
         }
         else{
             System.out.println("O terceiro número é o maior!");
         }

    }
}
