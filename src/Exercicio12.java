import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double fahrenheit = teclado.nextDouble();
        System.out.println((fahrenheit - 32) * 5 / 9);
    }
}
