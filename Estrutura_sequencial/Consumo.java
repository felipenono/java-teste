package Estrutura_sequencial;
import java.util.Scanner;
import java.util.Locale;

public class Consumo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        float distancia, consumo, medio;
        System.out.print("Distância percorrida (km): ");
        distancia = sc.nextFloat();
        System.out.print("Combustível consumido (litros): ");
        consumo = sc.nextFloat();
        medio = distancia / consumo;

        System.out.println("Consumo médio: " + String.format("%.3f", medio) + " km/L");




        sc.close();

    }
    
}
