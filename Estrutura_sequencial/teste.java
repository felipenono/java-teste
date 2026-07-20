package Estrutura_sequencial;
import java.util.Scanner;
public class teste {
    public static void main(String[] args) {

   float largura, altura, metro, area, preco;

    Scanner sc = new Scanner(System.in);
    System.out.println("Digite a largura do terreno: ");
    largura = sc.nextFloat();
    System.out.println("Digite a altura do terreno: ");
    altura = sc.nextFloat();
    System.out.println("Digite o preço do metro quadrado: ");
     metro = sc.nextFloat();

        area = largura * altura;
        preco = area * metro;

        System.out.println("Área do terreno: " + area);
        System.out.println("Preço do terreno: " + preco);

        sc.close();
    
    }
}
