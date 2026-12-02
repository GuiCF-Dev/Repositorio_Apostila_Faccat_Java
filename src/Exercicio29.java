import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        double c = teclado.nextDouble();
        if (a < b && a < c) {
            System.out.println(b + c);
        } else if (b < c) {
            System.out.println(a + c);
        } else {
            System.out.println(a + b);
        }
    }
}
