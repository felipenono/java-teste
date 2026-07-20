package Estrutura_sequencial;
import java.util.Scanner;

public class Retangulo { 

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);

        float base, altura, area, perimetro, diagonal;

        System.out.println("Digite a base do retângulo: ");
        base = sc.nextFloat();
        System.out.println("Digite a altura do retângulo: ");
        altura = sc.nextFloat();
        
        area = base * altura;
        perimetro = 2 * (base + altura);
        diagonal = (float) Math.sqrt((base * base) + (altura * altura));

        System.out.println("Área do retângulo: " + String.format("%.2f", area));
        System.out.println("Perímetro do retângulo: " + String.format("%.2f", perimetro));
        System.out.println("Diagonal do retângulo: " + String.format("%.2f", diagonal));

        sc.close();

    }


}