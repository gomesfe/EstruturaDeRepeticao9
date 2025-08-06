import java.util.Scanner;

public class Exemplo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor;

        System.out.println("Informe o Valor positivo e inteiro: ");
        valor=sc.nextInt();

       if(valor <= 0){
           System.out.println("Valor Inválido! Deve ser Positivo!!!!");
       }
       else {
           for (int cont = 1; cont <= valor; cont++){
            if (valor % cont == 0){
                System.out.println(cont + " ");
            }
           }
       }

    }
}
