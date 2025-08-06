import java.text.DecimalFormat;
import java.util.Scanner;

public class Exemplo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat formato = new DecimalFormat("#,##0.00");

        int Produto, tipo ;
        double valorcompra =0, valortotal;

        System.out.println("Informe a quantidade de produtos");
        Produto = sc.nextInt();

        for (int cont = 1; cont <= Produto; cont++){
            System.out.println("O preço do produto " + cont + " -->");
            valorcompra += sc.nextDouble();

        }
        System.out.println("\nTotal da compra R$ " + formato.format(valorcompra));
        System.out.println("Digite: \n 1 para pagamento à vista ou \n 2 para pagamento parcelado");
        tipo = sc.nextInt();

        switch (tipo){
            case 1 -> {
                valorcompra = valorcompra * 0.9;
                System.out.println(String.format("O valor da sua compra foi R$ " + formato.format(valorcompra)));
            }
            case 2 -> valorcompra = valorcompra * 1.155;
            System.out.println(String.format("O valor da sua compra foi R$ " + formato.format(valorcompra)))
        }
    }
}
