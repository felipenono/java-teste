package Estrutura_sequencial;
import java.util.Locale;
import java.util.Scanner;
public class Circulo {

    public static void main(String[] args) { 

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        float raio, area;
        System.out.print("Digite o raio do círculo: ");
        raio = sc.nextFloat();
        area = (float) (Math.PI * raio * raio);

        System.out.println("Área do círculo: " + String.format("%.3f", area));



        sc.close();
    
    }
    
}
