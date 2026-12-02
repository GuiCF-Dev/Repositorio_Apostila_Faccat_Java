import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        if (a > b) {
            System.out.println(a);
        } else {
            System.out.println(b);
        }
    }
}
