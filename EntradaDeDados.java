import java.util.Scanner;

public class EntradaDeDados {
    static void main(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = sc.next();
        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();
        System.out.println("Digite seu peso: ");
        double peso = sc.nextDouble();
        System.out.println("Digite sua altura: ");
        double altura = sc.nextDouble();

        System.out.println("seu nome: "+nome);
        System.out.println("sua idade: "+idade);
        System.out.println("seu peso: "+peso);
        System.out.println("sua altura: "+altura);
        System.out.printf("IMC = "+(peso/(altura * altura)));
    }

}
