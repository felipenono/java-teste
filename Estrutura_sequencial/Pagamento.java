package Estrutura_sequencial;
import java.util.Scanner;
import java.util.Locale;


public class Pagamento {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String nome;
        float horas, valor, pagamento;

        System.out.print("Digite o nome do funcionário: ");
        nome = sc.nextLine();
        System.out.print("Valor por hora: ");
        horas = sc.nextFloat();
        System.out.print("Horas trabalhadas: ");
        valor = sc.nextFloat();

        pagamento = horas * valor;
        System.out.println("O pagamento do funcionário " + nome + " é: " + String.format("%.2f", pagamento));
        
        
        sc.close();

    }

}
