import java.util.Scanner;

public class Exercicio26 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int atual = teclado.nextInt();
        int maxima = teclado.nextInt();
        int minima = teclado.nextInt();
        double media = (maxima + minima) / 2.0;
        System.out.println("Quantidade média: " + media);
        if (atual >= media) {
            System.out.println("Não efetuar compra");
        } else {
            System.out.println("Efetuar compra");
        }
    }
}
