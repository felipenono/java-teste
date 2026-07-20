// Fazer um programa para ler uma duração de tempo em segundos, daí imprimir na tela esta duração no formato horas:minutos:segundos.
package Estrutura_sequencial;
import java.util.Scanner;
import java.util.Locale;

public class Duracao {
    public static void main(String[] args) { 

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int duracao, horas, minutos, segundos;
        System.out.print("Digite a duração em segundos: ");
        duracao = sc.nextInt();

        horas = duracao / 3600;
        minutos = (duracao % 3600) / 60;
        segundos = duracao % 60;

        System.out.println("Duração: " + horas + ":" + minutos + ":" + segundos);




        sc.close();

    }
    
}
