package Estrutura_sequencial;
import java.util.Scanner;
import java.util.Locale;

public class Medidas {

    public static void main(String[] args) { 
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        float a, b, c, quadrado, triangulo, trapezio; 

        System.out.print("Digite o valor de A: ");
        a = sc.nextFloat();
        System.out.print("Digite o valor de B: ");
        b = sc.nextFloat();
        System.out.print("Digite o valor de C: ");
        c = sc.nextFloat();

        quadrado = a * a;
        triangulo = (a * b) / 2;
        trapezio = ((a + b) * c) / 2;

        System.out.println("Área do quadrado: " + String.format("%.4f", quadrado));
        System.out.println("Área do triângulo: " + String.format("%.4f", triangulo));
        System.out.println("Área do trapézio: " + String.format("%.4f", trapezio));


        sc.close();


    }
    
}
