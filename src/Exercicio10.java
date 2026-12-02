import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double custo = teclado.nextDouble();
        System.out.println(custo + custo * 0.28 + custo * 0.45);
    }
}
