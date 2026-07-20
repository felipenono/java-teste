package Estrutura_sequencial;
import java.util.Scanner;
public class Idades {
    public static void main(String[] args) { 

        Scanner sc = new Scanner(System.in);

        String nome1, nome2;
        int idade1, idade2;

        System.out.println("Dados da primeira pessoa: ");
        System.out.print("Nome: ");
        nome1 = sc.nextLine();
        System.out.print("Idade: ");
        idade1 = sc.nextInt();
        sc.nextLine(); // Limpar o buffer do teclado

        System.out.println("Dados da segunda pessoa: ");
        System.out.print("Nome: ");
        nome2 = sc.nextLine();
        System.out.print("Idade: ");
        idade2 = sc.nextInt();

        double media = (idade1 + idade2) / 2;
        System.out.println("Média de idades: " + String.format("%.1f", media));

        sc.close();





    }
    
}
