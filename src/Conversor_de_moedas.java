import java.util.Date;
import java.util.Scanner;
public class Conversor_de_moedas {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("====Conversor====");
            System.out.println("1 - Real para Dólar");
            System.out.println("2 - Real para Euro");
            System.out.println("3 - Dolar para Real");
            System.out.println("4 - Euro para Real");

            System.out.println(" Digite o nome da sua moeda de origem ");
            String moedaOriginal = scanner.nextLine();

            System.out.println(" ============================== ");

            System.out.println(" Digite o nome da moeda que deseja converter: ");
            String moedaDesejada = scanner.nextLine();

            System.out.println(" Quantas moedas você deseja converter ");
            double converter = scanner.nextDouble();

            System.out.println(" ======================= ");

            System.out.println(" Digite o valor de cotação de moedas desejada:");
            double valor;
            valor = scanner.nextDouble();

            System.out.println(" =============================== ");
        double cotacao;
        cotacao = converter / valor;

            System.out.println(" O valor da conversão de " + moedaOriginal + " moedaDesejada é de " +  cotacao);

            scanner.close();

    }
}