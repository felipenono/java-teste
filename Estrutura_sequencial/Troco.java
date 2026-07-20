package Estrutura_sequencial;
import java.util.Locale;
import java.util.Scanner;
public class Troco {

    public static void main(String[] args) { 
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        float produto, dinheiro, troco;
        int quantidade;

        System.out.print("Digite o valor total da produto: ");
        produto = sc.nextFloat();
        System.out.print("Quantidade comprada: ");
        quantidade = sc.nextInt();
        System.out.print("Dinheiro recebido: ");
        dinheiro = sc.nextFloat();

        troco = dinheiro - (produto * quantidade);
        System.out.print("Troco: " + String.format("%.2f", troco));

    

    
    sc.close();

    }
    
}
